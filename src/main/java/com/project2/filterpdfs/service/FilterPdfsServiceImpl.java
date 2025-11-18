package com.project2.filterpdfs.service;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.stereotype.Service;

@Service
public class FilterPdfsServiceImpl implements FilterPdfsService {

    private static final String ROOT_DIR = "D:\\content";
    private static final String OUTPUT_FILE = "D:\\content\\output.txt";

    @Override
    public List<String> getAllPdfFiles() throws IOException {

        try (Stream<java.nio.file.Path> listOfPdfs = Files.walk(Paths.get(ROOT_DIR))) {
            return listOfPdfs
                    .filter(Files::isRegularFile)
                    .filter(path -> path.toString().toLowerCase().endsWith(".pdf"))
                    .map(java.nio.file.Path::toString)
                    .collect(Collectors.toList());
        }
    }

    @Override
    public List<String> extractAllPdfContents(List<String> pdfFiles) {

        List<String> result = new ArrayList<>();

        // Clear the output file before writing combined text
        try {
            Files.write(Paths.get(OUTPUT_FILE), new byte[0]);  // blank file
        } catch (IOException e) {
            throw new RuntimeException("Unable to clear output file", e);
        }

        for (String pdfPath : pdfFiles) {
            String text = extractTextFromPdf(pdfPath);

            String formatted = text + "\n\n";

            result.add(formatted);

            // Write (append) to output.txt
            writeTextToFileAppend(OUTPUT_FILE, formatted);
        }

        System.out.println("Combined PDF text saved to: " + OUTPUT_FILE);

        return result;
    }

    private void writeTextToFileAppend(String outputFilePath, String text) {
        try {
            Files.write(
                    Paths.get(outputFilePath),
                    text.getBytes(),
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            );
        } catch (IOException e) {
            throw new RuntimeException("Error writing text file: " + outputFilePath, e);
        }
    }

    private String extractTextFromPdf(String pdfPath) {
        try (PDDocument document = PDDocument.load(new File(pdfPath))) {
            PDFTextStripper stripper = new PDFTextStripper();
            return stripper.getText(document);
        } catch (IOException e) {
            return "Error reading PDF: " + pdfPath + " | " + e.getMessage();
        }
    }
}
