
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
                withCredentials([
                    string(credentialsId:'my-mart-db-username',variable:'SQL_USERNAME'),
                    string(credentialsId:'my-mart-db-password',variable:'SQL_PASSWORD'),
                    string(credentialsId:'jwt-secret',variable:'JWT_SECRET')
                ]){
                    sh 'mvn test'
                }
            }
        }
    }

    post {
        always {
            echo 'Mart pipeline execution finished'
        }

        success {
            echo 'Mart build successful!'

            withCredentials([
                string(credentialsId:'my-mart-db-username',variable:'SQL_USERNAME'),
                string(credentialsId:'my-mart-db-password',variable:'SQL_PASSWORD'),
                string(credentialsId:'jwt-secret',variable:'JWT_SECRET')
            ]){
                withEnv(['DB_URL=jdbc:postgresql://database:5432/mart']){
                    sh '''
                        docker compose up --build
                    '''
              }
          }

        }

        failure {
            echo 'Mart build failed!'
        }
    }
}
