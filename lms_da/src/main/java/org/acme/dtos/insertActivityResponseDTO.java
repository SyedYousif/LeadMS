package org.acme.dtos;

import org.acme.util.ResponseParam;
import org.acme.util.Table;
import com.fasterxml.jackson.annotation.JsonInclude;


@JsonInclude(JsonInclude.Include.NON_NULL)
public class insertActivityResponseDTO {

    @Table(column = "ACTIVITY_ID")
    @ResponseParam (name = "ACTIVITY_ID")
    private Long ACTIVITY_ID;

    public Long getACTIVITY_ID() {
        return ACTIVITY_ID;
    }

    public void setACTIVITY_ID(Long aCTIVITY_ID) {
        ACTIVITY_ID = aCTIVITY_ID;
    }
}
