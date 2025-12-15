package com.codegnan.InterfacesAndAdopterPattern;

import java.util.ArrayList;
import java.util.List;

//FileLogger class implementing Logger
public class FileLogger implements Logger {
		private List<String> logs = new ArrayList<>(); // Store messages
		public void log(String message) {
			logs.add(message); // Add to list
		}
		public void clear() {
			logs.clear(); // Clear list
		}
		// Extra method to return messages
		public List<String> getLogs() {
			return logs;
		}
	}



