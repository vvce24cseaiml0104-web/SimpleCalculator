
pipeline {
    agent any

    tools {
        jdk 'JDK21'
        maven 'Maven3'
    }

    stages {

        stage('Git Checkout') {
            steps {
                git branch: 'main',
                url: 'https://github.com/vvce24cseaiml0104-web/SimpleCalculator.git'
            }
        }

        stage('Compile') {
            steps {
                sh 'mvn clean compile'
            }
        }

        stage('Unit Testing') {
            steps {
                sh 'mvn test'
            }
        }

        stage('SonarQube Analysis') {
            steps {
                withSonarQubeEnv('SonarQube') {
                    sh '''
                    mvn sonar:sonar \
                    -Dsonar.projectKey=Devopscie2 \
                    -Dsonar.projectName=Devopscie2
                    '''
                }
            }
        }

        stage('Package') {
            steps {
                sh 'mvn package -DskipTests'
            }
        }

        stage('Docker Build') {
            steps {
                sh 'docker build -t simplecalculator .'
            }
        }

        stage('Docker Run') {
            steps {
                sh '''
                docker rm -f simplecalculator || true
                docker run -d --name simplecalculator simplecalculator
                '''
            }
        }

        stage('Demo Failure') {
            steps {
                echo 'Creating intentional failure'
                sh 'exit 1'
            }
        }
    }

    post {
        always {
            junit allowEmptyResults: true,
                  testResults: 'target/surefire-reports/*.xml'
        }

        success {
            echo 'Pipeline completed successfully'
        }

        failure {
            echo 'Pipeline failed intentionally or due to an error'
        }
    }
}
