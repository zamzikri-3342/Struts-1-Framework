# Struts 1 Login Flow

A simple login example using Apache Struts 1.3, showing how a request travels from the JSP to the Action and back to a result page.

## Request Flow

```
login.jsp → web.xml → struts-config.xml → LoginForm.java → LoginAction.java → struts-config.xml → success.jsp / error.jsp
```

## Step-by-Step

### 1. `login.jsp`
The user enters a username and password and submits the form using `action="/login"`.

> When using the Struts tag `<html:form action="/login">`, Struts adds the `.do` extension automatically (`/login.do`). With a plain HTML `<form>`, write `action="login.do"` yourself.

### 2. `web.xml`
Routes every request ending in `.do` to the Struts `ActionServlet` (the front controller).

### 3. `struts-config.xml`
Maps the path `/login` to `LoginAction.java` and identifies `LoginForm.java` as the form bean.

### 4. `LoginForm.java`
Struts automatically fills the form properties by calling the setters (`setUsername()`, `setPassword()`).
There is no need to call `request.getParameter()` manually.

### 5. `LoginAction.java`
Retrieves the form data, runs the business logic (e.g. checking the credentials), and returns `mapping.findForward("success")` or `mapping.findForward("failure")`.

### 6. `struts-config.xml`
Resolves the forward name (`success` / `failure`) to the destination JSP.

### 7. Result JSP
Displays `success.jsp` if login succeeds, or `error.jsp` if it fails.

## Requirements
- Java 8 or above
- Apache Tomcat 9 (Struts 1 uses `javax.servlet`, so it does not run on Tomcat 10+)
- Struts 1.3.10 jars in `WEB-INF/lib`
