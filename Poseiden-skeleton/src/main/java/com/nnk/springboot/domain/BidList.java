package com.nnk.springboot.domain;

import jakarta.persistence.*;

@Entity
@Table(name = "bidlist")
public class BidList {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "BidListId")
    private Integer bidListId;

    // TODO: Map columns in data table BIDLIST with corresponding java fields
}

