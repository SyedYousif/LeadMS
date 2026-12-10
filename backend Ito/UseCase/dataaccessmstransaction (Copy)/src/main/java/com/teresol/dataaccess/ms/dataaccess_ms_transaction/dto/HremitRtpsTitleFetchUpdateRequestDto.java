package com.teresol.dataaccess.ms.dataaccess_ms_transaction.dto;

import javax.validation.constraints.NotNull;
import javax.ws.rs.QueryParam;

public class HremitRtpsTitleFetchUpdateRequestDto {

    @NotNull(message = "Branch Code Must Not Be Null")
    @QueryParam("branchCode")
    public String branchCode ;

    private Integer isactive;
    @NotNull(message = "rtpsId Must Not Be Null")
    private Long rtpsId;

    public String getBranchCode() {
        return branchCode;
    }

    public void setBranchCode(String branchCode) {
        this.branchCode = branchCode;
    }

    public Integer getIsactive() {
        return isactive;
    }

    public void setIsactive(Integer isactive) {
        this.isactive = isactive;
    }

    public Long getRtpsId() {
        return rtpsId;
    }

    public void setRtpsId(Long rtpsId) {
        this.rtpsId = rtpsId;
    }

    @Override
    public String toString() {
        return "HremitRtpsTitleFetchUpdateRequestDto{" +
                "branchCode='" + branchCode + '\'' +
                ", isactive='" + isactive + '\'' +
                ", rtpsId='" + rtpsId + '\'' +
                '}';
    }
}
