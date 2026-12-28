plugins {
	id("base")
	id("de.infolektuell.typst").version("1.0.1")
}

typst {
	sourceSets {
		register("docs") {
			documents = listOf("resume")
		}
	}
	version = "v0.15.1"
}
