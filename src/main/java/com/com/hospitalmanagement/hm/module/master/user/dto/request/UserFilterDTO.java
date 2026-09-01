package com.com.hospitalmanagement.hm.module.master.user.dto.request;


import com.com.hospitalmanagement.hm.common.enms.StatusEnms;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserFilterDTO {

    private String globalSearch;

    private String username;

    private String email;

    private String role;

    private StatusEnms status;

    private Integer page = 0;

    private Integer limit = 10;


}
