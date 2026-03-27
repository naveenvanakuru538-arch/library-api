package com.naveen.library_api.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class BorrowRequestDTO {

    private Long bookId;
    private Long borrowerId;

    // getters & setters

}
