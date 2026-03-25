package org.example.relations.embedded;

import javax.persistence.*;

@Embeddable
public class Address {


    @Basic(fetch = FetchType.EAGER)
    private String houseNo;



    public String getHouseNo() {
        return houseNo;
    }

    public void setHouseNo(String houseNo) {
        this.houseNo = houseNo;
    }

}
