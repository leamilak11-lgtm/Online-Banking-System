# Local build dependencies

The NetBeans Ant project expects these JAR files in this directory. They are not committed to the repository; obtain them from their official project or Maven Central and keep the filenames exact:

- `com.itextpdf:itextpdf:5.5.13.3` → `itextpdf-5.5.13.3.jar`
- `com.sun.activation:jakarta.activation:2.0.1` → `jakarta.activation-2.0.1.jar`
- `com.sun.mail:jakarta.mail:2.0.1` → `jakarta.mail-2.0.1.jar`
- `org.mindrot:jbcrypt:0.4` → `jbcrypt-0.4.jar`
- `com.mysql:mysql-connector-j:9.6.0` → `mysql-connector-j-9.6.0.jar`

Downloaded JAR files are ignored by Git. Review each dependency's license before redistribution.