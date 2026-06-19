package com.interiordesign.service;


import com.interiordesign.dto.ContactRequestDTO;
import com.interiordesign.dto.ContactResponseDTO;
import com.interiordesign.entity.Contact;
import com.interiordesign.exception.ResourceNotFoundException;
import com.interiordesign.repository.ContactRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ContactService {

    private final ContactRepository contactRepository;

    @Transactional
    public ContactResponseDTO saveInquiry(ContactRequestDTO dto) {
        Contact contact = Contact.builder()
                .name(dto.getName())
                .phone(dto.getPhone())
                .email(dto.getEmail())
                .message(dto.getMessage())
                .build();

        Contact saved = contactRepository.save(contact);
        return mapToResponseDTO(saved);
    }

    public List<ContactResponseDTO> getAllInquiries() {
        return contactRepository.findAll()
                .stream()
                .sorted((a, b) -> b.getCreatedAt().compareTo(a.getCreatedAt()))
                .map(this::mapToResponseDTO)
                .toList();
    }

    public ContactResponseDTO getInquiryById(Long id) {
        Contact contact = contactRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Inquiry not found with id: " + id));
        return mapToResponseDTO(contact);
    }

    @Transactional
    public void deleteInquiry(Long id) {
        if (!contactRepository.existsById(id)) {
            throw new ResourceNotFoundException("Inquiry not found with id: " + id);
        }
        contactRepository.deleteById(id);
    }

    public long countTotalLeads() {
        return contactRepository.count();
    }

    private ContactResponseDTO mapToResponseDTO(Contact contact) {
        return ContactResponseDTO.builder()
                .id(contact.getId())
                .name(contact.getName())
                .phone(contact.getPhone())
                .email(contact.getEmail())
                .message(contact.getMessage())
                .createdAt(contact.getCreatedAt())
                .build();
    }
}