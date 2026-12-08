pipeline {
    agent any

    tools {
        maven 'Maven'
    }

    triggers {
        pollSCM('H/1 * * * *')
    }

    stages {
        stage('Compile') {
            steps {
                bat 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                bat 'mvn test'
            }
        }

        stage('Package') {
            steps {
                bat 'mvn package -DskipTests'
            }
        }
        stage('Build Docker Image') {
    		steps {
        		bat 'docker build -t lunar-lander:local .'
    		}
		}
		stage('Push to Docker Hub') {
    		steps {
        		withDockerRegistry(registry: [url: '', credentialsId: 'dockerhub-creds']) {
            	bat 'docker tag lunar-lander:local ethandelacruz/lunar-lander:%BUILD_NUMBER%'
            	bat 'docker push ethandelacruz/lunar-lander:%BUILD_NUMBER%'
        	}
    	}
}
    }

    post {
	    always {
	        junit 'target/surefire-reports/*.xml'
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
}
}