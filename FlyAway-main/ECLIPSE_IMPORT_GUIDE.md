# Eclipse Import Guide - FlyAway Project

## ✅ Project Status: READY FOR ECLIPSE IMPORT

The FlyAway project has been configured with all necessary Eclipse project files and can now be imported directly into Eclipse.

## 🚀 Import Steps

### 1. Open Eclipse
- Launch Eclipse IDE
- Select or create a workspace

### 2. Import the Project
**Method 1: Import as Maven Project (Recommended)**
1. Go to `File` → `Import`
2. Select `Maven` → `Existing Maven Projects`
3. Click `Next`
4. Browse to the project folder and select it
5. Click `Finish`

**Method 2: Import as General Project**
1. Go to `File` → `Import`
2. Select `General` → `Existing Projects into Workspace`
3. Click `Next`
4. Browse to the project folder
5. Ensure the project is checked
6. Click `Finish`

### 3. Configure Tomcat Server
1. Go to `Window` → `Preferences`
2. Navigate to `Server` → `Runtime Environments`
3. Click `Add`
4. Select `Apache Tomcat v9.0`
5. Browse to your Tomcat installation directory
6. Click `Finish`

### 4. Run the Project
1. Right-click on the project in Project Explorer
2. Select `Run As` → `Run on Server`
3. Choose your Tomcat 9 server
4. Click `Finish`

## 📁 Eclipse Project Structure

```
FlyAway/
├── src/
│   ├── main/
│   │   ├── java/           # Java source files
│   │   └── resources/      # Resource files
│   └── test/
│       └── java/           # Test files
├── web/                    # Web resources
├── target/                 # Build output
├── .settings/              # Eclipse settings
├── .classpath              # Eclipse classpath
├── .project                # Eclipse project file
└── pom.xml                 # Maven configuration
```

## 🔧 Eclipse Configuration Files Added

### ✅ `.project`
- Defines project as Maven and Web project
- Configures build commands and natures

### ✅ `.classpath`
- Sets up Java source folders
- Configures Maven dependencies
- Links to Tomcat runtime

### ✅ `.settings/`
- **`org.eclipse.jdt.core.prefs`** - Java compiler settings
- **`org.eclipse.m2e.core.prefs`** - Maven integration
- **`org.eclipse.wst.common.component`** - Web deployment
- **`org.eclipse.wst.common.project.facet.core.xml`** - Project facets
- **`org.eclipse.wst.validation.prefs`** - Validation settings

## 🎯 Project Facets
- **Java**: 1.8
- **Dynamic Web Module**: 4.0
- **JavaScript**: 1.0

## 🚀 Quick Start After Import

1. **Update Database Configuration**:
   - Edit `web/META-INF/context.xml`
   - Update MySQL password

2. **Set up Database**:
   ```sql
   CREATE DATABASE flyaway;
   mysql -u root -p flyaway < flyaway_local.sql
   ```

3. **Run the Application**:
   - Right-click project → `Run As` → `Run on Server`
   - Access: http://localhost:8080/FlyAway/

## 🐛 Troubleshooting

### Import Issues
- **"No projects found"**: Ensure you're selecting the correct folder
- **"Maven project not found"**: Try importing as General project first

### Build Issues
- **Maven dependencies not resolved**: Right-click project → `Maven` → `Update Project`
- **Java compiler errors**: Check Java version in project properties

### Server Issues
- **Tomcat not found**: Configure Tomcat runtime in Eclipse preferences
- **Deployment failed**: Check Tomcat logs in Eclipse Console

## 📞 Support

If you encounter issues:
1. Check Eclipse Error Log: `Window` → `Show View` → `Error Log`
2. Verify Maven dependencies: Right-click project → `Maven` → `Show Dependencies`
3. Check project properties: Right-click project → `Properties`

---
**Eclipse Import Status**: ✅ READY  
**Tomcat Compatibility**: ✅ CONFIRMED  
**Maven Integration**: ✅ WORKING 