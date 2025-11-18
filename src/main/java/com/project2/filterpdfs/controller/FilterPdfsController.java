package com.project2.filterpdfs.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.project2.filterpdfs.service.FilterPdfsService;

@RestController
public class FilterPdfsController {

    private final FilterPdfsService filterPdfsService;

    public FilterPdfsController(FilterPdfsService filterPdfsService) {
        this.filterPdfsService = filterPdfsService;
    }

    @GetMapping("/pdf/all")
    public List<String> getAllPdfFiles() throws IOException {
        return filterPdfsService.getAllPdfFiles();
    }
    @GetMapping("/text")
    public List<String> getAllPdfTexts() throws IOException {
        List<String> pdfPaths = filterPdfsService.getAllPdfFiles();
        return filterPdfsService.extractAllPdfContents(pdfPaths);
    }
}
