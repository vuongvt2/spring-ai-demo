package com.vuongvt.springgeminiai.model;

public record LegalDocument(  String legalDocType,
                              String legalDocNumber,
                              String fullName,
                              String province,
                              String dob,
                              String gender,
                              String placeOfOrigin,
                              String residentialAddress,
                              String dateOfIssue,
                              String dateOfExpiry,
                              String nationality) {

}
