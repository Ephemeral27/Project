# Math Adventures project commands
# Run these commands from the repository root.

MVN ?= mvn
PYTHON ?= python

.PHONY: help app test package backend backend-test frontend clean

help:
	@echo "Math Adventures commands:"
	@echo "  make app          Run the JavaFX desktop application"
	@echo "  make test         Run JavaFX project tests"
	@echo "  make package      Build the JavaFX project"
	@echo "  make backend      Run the Spring Boot backend"
	@echo "  make backend-test Run backend tests"
	@echo "  make frontend     Start the browser demo at http://localhost:8000"
	@echo "  make clean        Clean both Maven projects"

app:
	$(MVN) javafx:run

test:
	$(MVN) test

package:
	$(MVN) package

backend:
	cd educational-backend && ./mvnw spring-boot:run

backend-test:
	cd educational-backend && ./mvnw test

frontend:
	$(PYTHON) -m http.server 8000 --directory frontend-demo

clean:
	$(MVN) clean
	cd educational-backend && ./mvnw clean
