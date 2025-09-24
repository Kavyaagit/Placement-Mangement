package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Certificate;
import com.example.demo.repository.CertificateRepo;

@Service
public class CertificateService {

    @Autowired
    private CertificateRepo crepo;

    // CREATE - Add new certificate
    public Certificate addCertificate(Certificate c) {
        return crepo.save(c);
    }

    // READ - Get all certificates
    public List<Certificate> getCertificates() {
        return crepo.findAll();
    }

    // READ - Get certificate by ID
    public Optional<Certificate> getCertificateById(Long id) {
        return crepo.findById(id);
    }

    // UPDATE - Update certificate details
    public Certificate updateCertificate(Certificate c) {
        if (c.getId() == null || !crepo.existsById(c.getId())) {
            return null; // or throw an exception
        }
        return crepo.save(c);
    }

    // DELETE - Delete certificate by ID
    public void deleteCertificate(Long id) {
        crepo.deleteById(id);
    }
}