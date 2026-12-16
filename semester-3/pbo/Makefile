
.PHONY: compile run clean

class ?=

compile:
	mvn compile

run:
	mvn exec:java -Dexec.mainClass="$(class)"
