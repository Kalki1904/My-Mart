
pipeline {
    agent any

    stages {
        stage('Checkout') {
            steps {
                echo 'Source code checkout'
            }
        }

        stage('Build') {
            steps {
                sh 'mvn clean compile'
            }
        }

        stage('Test') {
            steps {
                sh 'mvn test'
            }
        }
    }

    post {
        always {
            echo 'Mart pipeline execution finished'
        }

        success {
            echo 'Mart build successful!'
        }

        failure {
            echo 'Mart build failed!'
        }
    }
}
