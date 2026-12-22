package br.com.bigois.autocloseable;

import br.com.bigois.optional.Person;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

class ReportData {
	private final List<Person> personList;
	private final List<String> columns;
	private final Path reportPath;

	ReportData() {
		this.personList = initiatePersonList();
		this.columns = initiateColumns();
		this.reportPath = initiateReportPath();
	}

	List<Person> getPersonList() {
		return personList;
	}

	List<String> getColumns() {
		return columns;
	}

	Path getReportPath() {
		return reportPath;
	}

	private List<Person> initiatePersonList() {
		List<Person> people = new ArrayList<Person>();

		people.add(new Person("Guilherme", "Bigois"));
		people.add(new Person("Danna", "Bigois"));
		people.add(new Person("Zenaide", "Ferreira", "Bigois"));
		people.add(new Person("Paulo", "Fernando", "Bigois"));
		people.add(new Person("Bernardo", "Bigois"));
		people.add(new Person("Henrique", "Bigois"));

		return people;
	}

	private List<String> initiateColumns() {
		List<String> columns = new ArrayList<>();

		columns.add("First name");
		columns.add("Middle name");
		columns.add("Last name");

		return columns;
	}

	private Path initiateReportPath() {
		Path folder = Paths.get("output");
		Path report = folder.resolve("people-report.xlsx");

		return report;
	}
}
