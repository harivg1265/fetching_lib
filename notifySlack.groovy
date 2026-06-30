def checkCommitMessage(String keyword) {
    echo "Checking if commit message contains: ${keyword}"
    // Your Groovy/Shell logic here
}

def call(String status) {
    // Standardizes the log outputs for the whole company
    if (status.equalsIgnoreCase('SUCCESS')) {
        echo "🟢 SUCCESS: Pipeline completed successfully. Notifying Slack channel..."
    } else if (status.equalsIgnoreCase('FAILURE')) {
        echo "🔴 FAILURE: Pipeline failed! Sending urgent alert to Slack channel..."
    } else {
        echo "🟡 INFO: Pipeline status is ${status}."
    }
}
