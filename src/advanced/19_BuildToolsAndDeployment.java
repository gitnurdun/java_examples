/**
 * Build Tools and Dependency Management in Java
 * 
 * This example demonstrates build tools and dependency management concepts:
 * 1. Maven build lifecycle
 * 2. Gradle build scripts
 * 3. Dependency management
 * 4. Plugin systems
 * 5. Continuous Integration/Deployment
 * 6. Code quality tools
 * 7. Packaging and deployment
 */
import java.util.*;
import java.util.stream.*;
import java.nio.file.*;
import java.io.*;
import java.time.*;

// Simple dependency representation
class Dependency {
    private final String groupId;
    private final String artifactId;
    private final String version;
    private final String scope;
    
    public Dependency(String groupId, String artifactId, String version, String scope) {
        this.groupId = groupId;
        this.artifactId = artifactId;
        this.version = version;
        this.scope = scope;
    }
    
    public String getGroupId() { return groupId; }
    public String getArtifactId() { return artifactId; }
    public String getVersion() { return version; }
    public String getScope() { return scope; }
    
    @Override
    public String toString() {
        return groupId + ":" + artifactId + ":" + version + (scope != null ? ":" + scope : "");
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Dependency that = (Dependency) o;
        return Objects.equals(groupId, that.groupId) &&
               Objects.equals(artifactId, that.artifactId) &&
               Objects.equals(version, that.version);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(groupId, artifactId, version);
    }
}

// Simple project representation
class Project {
    private final String name;
    private final String version;
    private final List<Dependency> dependencies;
    private final List<String> modules;
    
    public Project(String name, String version) {
        this.name = name;
        this.version = version;
        this.dependencies = new ArrayList<>();
        this.modules = new ArrayList<>();
    }
    
    public void addDependency(Dependency dependency) {
        dependencies.add(dependency);
    }
    
    public void addModule(String module) {
        modules.add(module);
    }
    
    public String getName() { return name; }
    public String getVersion() { return version; }
    public List<Dependency> getDependencies() { return new ArrayList<>(dependencies); }
    public List<String> getModules() { return new ArrayList<>(modules); }
    
    @Override
    public String toString() {
        return "Project{name='" + name + "', version='" + version + 
               "', dependencies=" + dependencies.size() + ", modules=" + modules.size() + "}";
    }
}

// Simple build tool simulation
class BuildTool {
    private final String name;
    private final Project project;
    private final List<String> buildSteps;
    
    public BuildTool(String name, Project project) {
        this.name = name;
        this.project = project;
        this.buildSteps = new ArrayList<>();
    }
    
    public void clean() {
        buildSteps.add("[" + name + "] Cleaning build directory");
        System.out.println("[" + name + "] Cleaning build directory");
    }
    
    public void compile() {
        buildSteps.add("[" + name + "] Compiling source code");
        System.out.println("[" + name + "] Compiling source code");
        
        // Simulate compilation
        try {
            Thread.sleep(1000);  // Simulate compilation time
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
    
    public void test() {
        buildSteps.add("[" + name + "] Running tests");
        System.out.println("[" + name + "] Running tests");
        
        // Simulate test execution
        int totalTests = 25;
        int passedTests = 23;
        int failedTests = 2;
        
        System.out.println("[" + name + "] Tests run: " + totalTests + 
                          ", Passed: " + passedTests + ", Failed: " + failedTests);
        
        if (failedTests > 0) {
            System.out.println("[" + name + "] BUILD FAILURE - There are test failures");
        }
    }
    
    public void packageProject() {
        buildSteps.add("[" + name + "] Packaging project");
        System.out.println("[" + name + "] Packaging project");
        
        String artifactName = project.getName() + "-" + project.getVersion() + ".jar";
        System.out.println("[" + name + "] Created artifact: " + artifactName);
    }
    
    public void install() {
        buildSteps.add("[" + name + "] Installing to local repository");
        System.out.println("[" + name + "] Installing to local repository");
    }
    
    public void deploy() {
        buildSteps.add("[" + name + "] Deploying to remote repository");
        System.out.println("[" + name + "] Deploying to remote repository");
    }
    
    public void build() {
        System.out.println("[" + name + "] Starting build for " + project.getName());
        clean();
        compile();
        test();
        packageProject();
        install();
        System.out.println("[" + name + "] BUILD SUCCESS");
        System.out.println("[" + name + "] Total time: ~2 seconds");
    }
    
    public List<String> getBuildSteps() {
        return new ArrayList<>(buildSteps);
    }
}

// Simple code quality analyzer
class CodeQualityAnalyzer {
    private final String toolName;
    private final Map<String, Integer> issues;
    
    public CodeQualityAnalyzer(String toolName) {
        this.toolName = toolName;
        this.issues = new HashMap<>();
    }
    
    public void analyze(String sourceCode) {
        System.out.println("[" + toolName + "] Analyzing code quality...");
        
        // Simulate analysis
        issues.put("Code Smells", 15);
        issues.put("Bugs", 3);
        issues.put("Vulnerabilities", 1);
        issues.put("Security Hotspots", 2);
        
        System.out.println("[" + toolName + "] Analysis complete:");
        issues.forEach((type, count) -> 
            System.out.println("  " + type + ": " + count));
        
        int totalIssues = issues.values().stream().mapToInt(Integer::intValue).sum();
        System.out.println("[" + toolName + "] Total issues: " + totalIssues);
        
        if (totalIssues > 10) {
            System.out.println("[" + toolName + "] Code quality rating: C");
        } else if (totalIssues > 5) {
            System.out.println("[" + toolName + "] Code quality rating: B");
        } else {
            System.out.println("[" + toolName + "] Code quality rating: A");
        }
    }
}

public class BuildToolsAndDeployment {
    public static void main(String[] args) {
        System.out.println("Build Tools and Dependency Management in Java:");
        
        // Maven concepts
        System.out.println("\n1. Maven Concepts:");
        demonstrateMaven();
        
        // Gradle concepts
        System.out.println("\n2. Gradle Concepts:");
        demonstrateGradle();
        
        // Dependency management
        System.out.println("\n3. Dependency Management:");
        demonstrateDependencyManagement();
        
        // Build lifecycle
        System.out.println("\n4. Build Lifecycle:");
        demonstrateBuildLifecycle();
        
        // Code quality tools
        System.out.println("\n5. Code Quality Tools:");
        demonstrateCodeQuality();
        
        // CI/CD concepts
        System.out.println("\n6. CI/CD Concepts:");
        demonstrateCICD();
        
        // Packaging and deployment
        System.out.println("\n7. Packaging and Deployment:");
        demonstratePackaging();
    }
    
    public static void demonstrateMaven() {
        System.out.println("Maven concepts:");
        
        System.out.println("Maven project structure:");
        System.out.println("  my-app/");
        System.out.println("  ├── pom.xml");
        System.out.println("  ├── src/");
        System.out.println("  │   ├── main/");
        System.out.println("  │   │   ├── java/");
        System.out.println("  │   │   └── resources/");
        System.out.println("  │   └── test/");
        System.out.println("  │       ├── java/");
        System.out.println("  │       └── resources/");
        System.out.println("  └── target/");
        
        System.out.println("\nSample pom.xml:");
        System.out.println("```xml");
        System.out.println("<project>");
        System.out.println("  <modelVersion>4.0.0</modelVersion>");
        System.out.println("  <groupId>com.example</groupId>");
        System.out.println("  <artifactId>my-app</artifactId>");
        System.out.println("  <version>1.0.0</version>");
        System.out.println("  <dependencies>");
        System.out.println("    <dependency>");
        System.out.println("      <groupId>junit</groupId>");
        System.out.println("      <artifactId>junit</artifactId>");
        System.out.println("      <version>4.12</version>");
        System.out.println("      <scope>test</scope>");
        System.out.println("    </dependency>");
        System.out.println("  </dependencies>");
        System.out.println("</project>");
        System.out.println("```");
        
        System.out.println("\nMaven commands:");
        System.out.println("  mvn clean compile");
        System.out.println("  mvn test");
        System.out.println("  mvn package");
        System.out.println("  mvn install");
        System.out.println("  mvn deploy");
    }
    
    public static void demonstrateGradle() {
        System.out.println("Gradle concepts:");
        
        System.out.println("Gradle project structure:");
        System.out.println("  my-app/");
        System.out.println("  ├── build.gradle");
        System.out.println("  ├── settings.gradle");
        System.out.println("  ├── src/");
        System.out.println("  │   ├── main/");
        System.out.println("  │   │   ├── java/");
        System.out.println("  │   │   └── resources/");
        System.out.println("  │   └── test/");
        System.out.println("  │       ├── java/");
        System.out.println("  │       └── resources/");
        System.out.println("  └── build/");
        
        System.out.println("\nSample build.gradle:");
        System.out.println("```gradle");
        System.out.println("plugins {");
        System.out.println("    id 'java'");
        System.out.println("}");
        System.out.println("");
        System.out.println("group = 'com.example'");
        System.out.println("version = '1.0.0'");
        System.out.println("");
        System.out.println("repositories {");
        System.out.println("    mavenCentral()");
        System.out.println("}");
        System.out.println("");
        System.out.println("dependencies {");
        System.out.println("    testImplementation 'junit:junit:4.12'");
        System.out.println("}");
        System.out.println("");
        System.out.println("jar {");
        System.out.println("    manifest {");
        System.out.println("        attributes 'Main-Class': 'com.example.Main'");
        System.out.println("    }");
        System.out.println("}");
        System.out.println("```");
        
        System.out.println("\nGradle commands:");
        System.out.println("  gradle clean compileJava");
        System.out.println("  gradle test");
        System.out.println("  gradle build");
        System.out.println("  gradle publish");
    }
    
    public static void demonstrateDependencyManagement() {
        System.out.println("Dependency management:");
        
        Project project = new Project("my-web-app", "2.1.0");
        
        // Add dependencies
        project.addDependency(new Dependency("org.springframework", "spring-web", "5.3.9", "compile"));
        project.addDependency(new Dependency("org.springframework", "spring-webmvc", "5.3.9", "compile"));
        project.addDependency(new Dependency("com.fasterxml.jackson.core", "jackson-databind", "2.12.4", "compile"));
        project.addDependency(new Dependency("junit", "junit", "4.13.2", "test"));
        project.addDependency(new Dependency("org.mockito", "mockito-core", "3.11.2", "test"));
        
        System.out.println("Project dependencies:");
        project.getDependencies().forEach(dep -> 
            System.out.println("  " + dep));
        
        System.out.println("\nDependency scopes:");
        System.out.println("  compile - Required for compilation and runtime");
        System.out.println("  provided - Required for compilation but provided at runtime");
        System.out.println("  runtime - Not required for compilation but needed at runtime");
        System.out.println("  test - Only required for testing");
        System.out.println("  system - Similar to provided but requires absolute path");
        
        System.out.println("\nDependency resolution:");
        System.out.println("  Transitive dependencies");
        System.out.println("  Version conflicts");
        System.out.println("  Exclusions");
        System.out.println("  Bill of Materials (BOM)");
    }
    
    public static void demonstrateBuildLifecycle() {
        System.out.println("Build lifecycle demonstration:");
        
        Project project = new Project("sample-app", "1.0.0");
        BuildTool maven = new BuildTool("Maven", project);
        
        // Add some dependencies for realism
        project.addDependency(new Dependency("junit", "junit", "4.13.2", "test"));
        project.addDependency(new Dependency("org.slf4j", "slf4j-api", "1.7.32", "compile"));
        
        System.out.println("Project: " + project);
        maven.build();
        
        System.out.println("\nBuild steps executed:");
        maven.getBuildSteps().forEach(step -> System.out.println("  " + step));
        
        System.out.println("\nMaven lifecycle phases:");
        System.out.println("  validate - Validate project");
        System.out.println("  compile - Compile source code");
        System.out.println("  test - Run tests");
        System.out.println("  package - Package compiled code");
        System.out.println("  verify - Run integration tests");
        System.out.println("  install - Install to local repository");
        System.out.println("  deploy - Deploy to remote repository");
    }
    
    public static void demonstrateCodeQuality() {
        System.out.println("Code quality tools:");
        
        String sampleCode = "public class Sample {\n" +
                           "    public void method() {\n" +
                           "        int x = 0;\n" +
                           "        // TODO: Implement this method\n" +
                           "    }\n" +
                           "}";
        
        // SonarQube simulation
        CodeQualityAnalyzer sonar = new CodeQualityAnalyzer("SonarQube");
        sonar.analyze(sampleCode);
        
        System.out.println("\nOther code quality tools:");
        System.out.println("  Checkstyle - Coding standards");
        System.out.println("  PMD - Static code analysis");
        System.out.println("  FindBugs/SpotBugs - Bug detection");
        System.out.println("  JaCoCo - Code coverage");
        System.out.println("  JDepend - Design quality metrics");
        
        System.out.println("\nCode quality metrics:");
        System.out.println("  Cyclomatic complexity");
        System.out.println("  Code coverage");
        System.out.println("  Duplication");
        System.out.println("  Maintainability");
        System.out.println("  Reliability");
        System.out.println("  Security");
    }
    
    public static void demonstrateCICD() {
        System.out.println("CI/CD concepts:");
        
        System.out.println("Continuous Integration:");
        System.out.println("  - Automated builds on every commit");
        System.out.println("  - Automated testing");
        System.out.println("  - Immediate feedback");
        System.out.println("  - Version control integration");
        
        System.out.println("\nContinuous Deployment:");
        System.out.println("  - Automated deployment to production");
        System.out.println("  - Feature flags");
        System.out.println("  - Rollback capabilities");
        System.out.println("  - Monitoring and alerting");
        
        System.out.println("\nPopular CI/CD tools:");
        System.out.println("  Jenkins");
        System.out.println("  GitLab CI/CD");
        System.out.println("  GitHub Actions");
        System.out.println("  Travis CI");
        System.out.println("  CircleCI");
        System.out.println("  Bamboo");
        
        System.out.println("\nSample GitHub Actions workflow:");
        System.out.println("```yaml");
        System.out.println("name: Java CI");
        System.out.println("on: [push]");
        System.out.println("jobs:");
        System.out.println("  build:");
        System.out.println("    runs-on: ubuntu-latest");
        System.out.println("    steps:");
        System.out.println("    - uses: actions/checkout@v2");
        System.out.println("    - name: Set up JDK 11");
        System.out.println("      uses: actions/setup-java@v2");
        System.out.println("      with:");
        System.out.println("        java-version: '11'");
        System.out.println("    - name: Build with Maven");
        System.out.println("      run: mvn clean install");
        System.out.println("```");
    }
    
    public static void demonstratePackaging() {
        System.out.println("Packaging and deployment:");
        
        System.out.println("Java packaging options:");
        System.out.println("  JAR - Java Archive (libraries, applications)");
        System.out.println("  WAR - Web Archive (web applications)");
        System.out.println("  EAR - Enterprise Archive (enterprise applications)");
        
        System.out.println("\nJAR file structure:");
        System.out.println("  META-INF/");
        System.out.println("  ├── MANIFEST.MF");
        System.out.println("  └── maven/");
        System.out.println("  com/");
        System.out.println("  └── example/");
        System.out.println("      └── MyClass.class");
        
        System.out.println("\nDeployment options:");
        System.out.println("  Traditional deployment:");
        System.out.println("    - Application servers (Tomcat, JBoss, WebLogic)");
        System.out.println("    - Standalone applications");
        System.out.println("  Container deployment:");
        System.out.println("    - Docker containers");
        System.out.println("    - Kubernetes orchestration");
        System.out.println("  Cloud deployment:");
        System.out.println("    - AWS Elastic Beanstalk");
        System.out.println("    - Google App Engine");
        System.out.println("    - Azure App Service");
        
        System.out.println("\nApplication servers:");
        System.out.println("  Apache Tomcat - Servlet container");
        System.out.println("  JBoss/WildFly - Full Java EE");
        System.out.println("  WebLogic - Oracle enterprise server");
        System.out.println("  WebSphere - IBM enterprise server");
        
        System.out.println("\nModern deployment:");
        System.out.println("  Microservices architecture");
        System.out.println("  Serverless functions");
        System.out.println("  Cloud-native applications");
        System.out.println("  Twelve-factor app methodology");
    }
}