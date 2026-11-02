# Online Banking System

A Java web application that models common banking workflows for customer, manager, and administrator roles. The app uses JSP pages, Jakarta Servlets, MySQL, and Apache Tomcat.

## What it includes

- Customer registration and sign-in, account dashboards, deposits, withdrawals, transfers, bill payments, loans, scheduled payments, complaints, and account statements
- Manager workflows for KYC, loan, withdrawal, external transfer, and complaint review
- Administrator pages for account and manager management, system settings, audit logs, and transaction reversals
- MySQL schema and seed data in `web/sql/database.sql`
- CSRF and XSS filters, password hashing, and audit logging code

This is an educational/demo project. It has not been reviewed for production banking or financial use. Do not connect it to real bank accounts, handle real funds, or use real customer data. The SQL file creates demo accounts with weak sample passwords; change or remove those accounts before any deployment.

## Technology and prerequisites

- JDK 25 (the supplied NetBeans project targets Java 25)
- Apache NetBeans with Ant support
- Apache Tomcat 10.1
- MySQL
- The dependency JARs listed in [`lib/README.md`](lib/README.md)

The repository does not include downloaded dependency JARs. NetBeans Ant expects them in `lib/` with the filenames listed there.

## Database setup

From the project root, create the schema and demo data with:

```sh
mysql -u root -p < web/sql/database.sql
```

The script creates and selects the `gojjam_bank` database. Use a local development database only. For a real deployment, remove the demo account inserts and create a database user with only the permissions the app needs.

## Configuration

Database settings are read from environment variables. Defaults are for local development only.

| Variable | Default | Purpose |
| --- | --- | --- |
| `DB_HOST` | `localhost` | MySQL server host |
| `DB_PORT` | `3306` | MySQL server port |
| `DB_NAME` | `gojjam_bank` | Database name |
| `DB_USER` | `root` | MySQL username |
| `DB_PASSWORD` | empty | MySQL password |
| `SMTP_HOST` | `smtp.gmail.com` | Outbound mail server |
| `SMTP_PORT` | `587` | Outbound mail port |
| `SMTP_USER` | empty | SMTP account username |
| `SMTP_PASSWORD` | empty | SMTP account password or app password |
| `BANK_FROM_NAME` | `Gojjam International Bank` | Sender display name |
| `BANK_COMPLAINT_EMAIL` | empty | Mailbox for complaint notifications |

Set secrets in the environment of the process that runs Tomcat. Do not put them in source files or commit them. Email notifications are skipped when the SMTP or complaint mailbox settings are missing.

## Open and run in NetBeans

1. Download the dependency JARs into `lib/` using the names in [`lib/README.md`](lib/README.md).
2. Open this folder in NetBeans as an existing Ant web project.
3. Configure the project to use JDK 25 and a local Tomcat 10.1 server.
4. Configure the database and optional SMTP environment variables for the Tomcat process.
5. Build and run the project from NetBeans. The app context is `/Online_Banking_System`.

The NetBeans project files are included. Local NetBeans settings under `nbproject/private/`, generated `build/` and `dist/` output, and local dependency JARs are ignored by Git.

## Repository contents

- `src/java/` — Java servlets, services, DAOs, models, filters, and utilities
- `web/jsp/` — customer, manager, administrator, authentication, and error pages
- `web/sql/database.sql` — schema and demo data
- `nbproject/` and `build.xml` — NetBeans Ant project configuration

No license has been provided for this project. All rights remain with the relevant rights holders unless a license is added.