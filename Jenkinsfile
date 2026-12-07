pipeline {

    agent any

    tools {
        jdk 'JDK'
        maven 'Maven'
    }

    options {
        timestamps()
    }

    stages {

        stage('Checkout Code') {
            steps {
                echo 'Downloading source code from GitHub'

                git branch: 'main',
                    url: 'https://github.com/Abhijith290526/cucumber-selenium.git'
            }
        }

        stage('Verify Environment') {
            steps {
                bat 'java -version'
                bat 'mvn -version'
            }
        }

        stage('Build & Test') {
            steps {
                bat 'mvn clean test'
            }
        }
    }

    post {

        always {

            // Publish JUnit XML results
            junit(
                testResults: 'target/surefire-reports/TEST-*.xml',
                allowEmptyResults: true
            )

            // Publish Cucumber HTML report
            publishHTML(target: [
                reportDir: 'target/cucumber-reports',
                reportFiles: 'cucumber.html',
                reportName: 'Cucumber HTML Report',
                keepAll: true,
                alwaysLinkToLastBuild: true,
                allowMissing: true
            ])

            // Archive HTML, JSON and XML reports
            archiveArtifacts(
                artifacts: 'target/cucumber-reports/*, target/surefire-reports/*.xml',
                allowEmptyArchive: true
            )
        }

        success {
            echo 'Build and test execution successful!'
        }

        failure {
            echo 'Build or test execution failed!'
        }
    }
}