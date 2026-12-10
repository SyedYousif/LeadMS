package com.teresol.dataaccess.ms.dataaccess_ms_transaction.querystores.hremitrtpstitlefetchtlqueries;

import com.teresol.dataaccess.ms.dataaccess_ms_transaction.dto.HremitRtpsTitleFetchUpdateRequestDto;

import javax.enterprise.context.RequestScoped;
import java.util.HashMap;
import java.util.Map;
@RequestScoped
public class HremitRtpsTitleFetchTlUpdateQuery {


    /**
     * Map is created and key value is store in this Map.
     * Map consists of Query of HREMIT_RTPS_TITLE_FETCH_TL table and the Error message.
     * Query Store for updating Transaction Details Data.
     * @param hremitRtpsTitleFetchUpdateRequestDto
     * @return Map of Query and its error.
     */
    public Map<String,String> updateTitleFetchQuery(HremitRtpsTitleFetchUpdateRequestDto hremitRtpsTitleFetchUpdateRequestDto){
        Map<String,String> queryMapObj=new HashMap<>();
        String query = "update HREMIT_RTPS_TITLE_FETCH_TL set ISACTIVE="+hremitRtpsTitleFetchUpdateRequestDto.getIsactive()+" where RTPSID="+hremitRtpsTitleFetchUpdateRequestDto.getRtpsId()+"";
        queryMapObj.put("queryString",query);
        queryMapObj.put("errorMessage","TieUp 202: No Data Updated Against RTPSID ="+hremitRtpsTitleFetchUpdateRequestDto.getRtpsId()+"");
        return queryMapObj;
    }
}
