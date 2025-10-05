# Makefile for Java Examples
# This Makefile helps compile and run the Java examples

# Java compiler and runtime
JAVAC = javac
JAVA = java

# Source directories
BASIC_SRC = src/basic
ADVANCED_SRC = src/advanced

# Find all Java files
BASIC_JAVA_FILES = $(wildcard $(BASIC_SRC)/*.java)
ADVANCED_JAVA_FILES = $(wildcard $(ADVANCED_SRC)/*.java)
ALL_JAVA_FILES = $(BASIC_JAVA_FILES) $(ADVANCED_JAVA_FILES)

# Class files (replace .java with .class and change directory)
BASIC_CLASS_FILES = $(BASIC_JAVA_FILES:.java=.class)
ADVANCED_CLASS_FILES = $(ADVANCED_JAVA_FILES:.java=.class)

# Default target
.PHONY: all clean basic advanced run-hello run-collections run-streams run-app help

all: basic advanced
	@echo "All examples compiled successfully!"

basic: $(BASIC_CLASS_FILES)
	@echo "Basic examples compiled successfully!"

advanced: $(ADVANCED_CLASS_FILES)
	@echo "Advanced examples compiled successfully!"

# Pattern rule for compiling basic examples
$(BASIC_SRC)/%.class: $(BASIC_SRC)/%.java
	$(JAVAC) $<

# Pattern rule for compiling advanced examples
$(ADVANCED_SRC)/%.class: $(ADVANCED_SRC)/%.java
	$(JAVAC) $<

# Run examples
run-hello:
	$(JAVA) -cp src/basic HelloWorld

run-collections:
	$(JAVA) -cp src/basic CollectionsFramework

run-streams:
	$(JAVA) -cp src/advanced StreamsAPI

run-app:
	$(JAVA) -cp src/advanced ComprehensiveApplication

# Clean compiled classes
clean:
	rm -f $(BASIC_SRC)/*.class $(ADVANCED_SRC)/*.class
	@echo "Cleaned compiled classes"

# Help target
help:
	@echo "Java Examples Makefile"
	@echo "====================="
	@echo "Available targets:"
	@echo "  all             - Compile all examples"
	@echo "  basic           - Compile basic examples"
	@echo "  advanced        - Compile advanced examples"
	@echo "  run-hello       - Run HelloWorld example"
	@echo "  run-collections - Run Collections Framework example"
	@echo "  run-streams     - Run Streams API example"
	@echo "  run-app         - Run Comprehensive Application example"
	@echo "  clean           - Remove compiled classes"
	@echo "  help            - Show this help message"