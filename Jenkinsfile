pipeline {
    agent any

    triggers {
        pollSCM('H/1 * * * *')
    }

    stages {
        stage('Compile') {
            steps {
                script {
                    if (isUnix()) {
                        sh 'mvn clean compile'
                    } else {
                        bat 'mvn clean compile'
                    }
                }
            }
        }

        stage('Test') {
            steps {
                script {
                    if (isUnix()) {
                        sh 'mvn test'
                    } else {
                        bat 'mvn test'
                    }
                }
            }
        }

        stage('Package') {
            steps {
                script {
                    if (isUnix()) {
                        sh 'mvn package -DskipTests'
                    } else {
                        bat 'mvn package -DskipTests'
                    }
                }
            }
        }

        stage('Build Docker Image') {
            steps {
                script {
                    if (isUnix()) {
                        sh 'docker build -t lunar-lander:local .'
                    } else {
                        bat 'docker build -t lunar-lander:local .'
                    }
                }
            }
        }

        stage('Push to Docker Hub') {
            steps {
                withCredentials([usernamePassword(
                    credentialsId: 'dockerhub-creds',
                    usernameVariable: 'DOCKER_USER',
                    passwordVariable: 'DOCKER_TOKEN'
                )]) {
                    script {
                        if (isUnix()) {
                            sh '''
                                echo "$DOCKER_TOKEN" | docker login -u "$DOCKER_USER" --password-stdin
                                docker tag lunar-lander:local ethandelacruz/lunar-lander:aws-$BUILD_NUMBER
                                docker push ethandelacruz/lunar-lander:aws-$BUILD_NUMBER
                            '''
                        } else {
                            bat '''
                                echo %DOCKER_TOKEN%| docker login -u "%DOCKER_USER%" --password-stdin
                                docker tag lunar-lander:local ethandelacruz/lunar-lander:%BUILD_NUMBER%
                                docker push ethandelacruz/lunar-lander:%BUILD_NUMBER%
                            '''
                        }
                    }
                }
            }
        }
    }

    post {
        always {
            junit testResults: 'target/surefire-reports/*.xml',
                  allowEmptyResults: true
        }

        success {
            emailext(
                to: 'andrewzmueller19@gmail.com',
                subject: "Build #${env.BUILD_NUMBER} Successful",
                body: "The Lunar Lander pipeline completed successfully."
            )
        }

        failure {
            emailext(
                to: 'andrewzmueller19@gmail.com',
                subject: "Build #${env.BUILD_NUMBER} Failed",
                body: "The Lunar Lander pipeline failed. Check Jenkins for details."
            )
        }

        cleanup {
            script {
                if (isUnix()) {
                    sh 'docker logout'
                } else {
                    bat 'docker logout'
                }
            }
        }
    }
}
