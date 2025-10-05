#!/bin/bash

# Java Examples Build Script
# This script helps compile and run the Java examples

echo "Java Examples Build Script"
echo "========================="

# Check if Java is installed
if ! command -v javac &> /dev/null
then
    echo "ERROR: Java is not installed or not in PATH"
    exit 1
fi

# Display Java version
echo "Java version:"
java -version
echo ""

# Function to compile examples
compile_examples() {
    local dir=$1
    local name=$2
    
    echo "Compiling $name examples..."
    if javac $dir/*.java; then
        echo "✓ $name examples compiled successfully"
    else
        echo "✗ Failed to compile $name examples"
        exit 1
    fi
    echo ""
}

# Function to run example
run_example() {
    local classname=$1
    local description=$2
    
    echo "Running $description..."
    echo "----------------------------------------"
    java $classname
    echo "----------------------------------------"
    echo ""
}

# Main menu
show_menu() {
    echo "Select an option:"
    echo "1. Compile all basic examples"
    echo "2. Compile all advanced examples"
    echo "3. Compile all examples"
    echo "4. Run HelloWorld example"
    echo "5. Run Collections Framework example"
    echo "6. Run Streams API example"
    echo "7. Run Comprehensive Application example"
    echo "8. Exit"
    echo ""
}

# Main loop
while true; do
    show_menu
    read -p "Enter your choice (1-8): " choice
    
    case $choice in
        1)
            compile_examples "src/basic" "basic"
            ;;
        2)
            compile_examples "src/advanced" "advanced"
            ;;
        3)
            compile_examples "src/basic" "basic"
            compile_examples "src/advanced" "advanced"
            ;;
        4)
            run_example "HelloWorld" "HelloWorld example"
            ;;
        5)
            run_example "CollectionsFramework" "Collections Framework example"
            ;;
        6)
            run_example "StreamsAPI" "Streams API example"
            ;;
        7)
            run_example "ComprehensiveApplication" "Comprehensive Application example"
            ;;
        8)
            echo "Goodbye!"
            exit 0
            ;;
        *)
            echo "Invalid option. Please try again."
            echo ""
            ;;
    esac
done