package com.codegnan.InterfacesAndAdopterPattern;
	class PrinterAdapter implements ModernPrinter {
	    private LegacyPrinter legacyPrinter;

	    public PrinterAdapter() {
	        legacyPrinter = new LegacyPrinter();
	    }

	    @Override
	    public void printModern(String message) {
	        legacyPrinter.printLegacy(message);
	    }
	}


