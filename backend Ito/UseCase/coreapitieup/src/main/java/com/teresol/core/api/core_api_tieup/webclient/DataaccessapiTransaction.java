package com.teresol.core.api.core_api_tieup.webclient;

/**
 * Following classes are imported in the class:
 *
 *  All the Custom Classes and Dtos imports:
 *
 * TransactionDetailRequestDto:               TransactionDetailRequestDto contains all the request parameters to perform the transactionDetail endpoint respectively. It is passed as the parameter in getTransactionDetail, getResponseCodeTransactionDetail, getRefNoTransactionDetail respectively method which further passes it to MainTransactionService method.
 * TransactionDetailResponseDto:              TransactionDetailResponseDto contains all the response parameters which will be returned as result of the transactionDetail endpoint respectively. It is the return tpe of that TransactionDetailResponseDto method.
 * TransactionDetailsUpdateRequestDto:        TransactionDetailsUpdateRequestDto contains all the request parameters to perform the transactionDetail endpoint respectively. It is passed as the parameter in UpdateTransactionDetails method which further passes it to MainTransactionService method.
 * TransactionDetailsUpdateResponseDto:       TransactionDetailsUpdateResponseDto contains all the response parameters which will be returned as result of the transactionDetail endpoint respectively. It is the return type of that TransactionDetailsUpdateResponseDto method.
 * transactionDetailPostRequestDto:           TransactionDetailsUpdateRequestDto contains all the request parameters to perform the transactionDetail, tlwpGenericInserttransactionDetail endpoint respectively. It is passed as the parameter in insertTransactionDetails,tlwpGenericInserttransactionDetail methods respectively which further passes it to MainTransactionService method.
 * TransactionDetailPostResponseDto:          TransactionDetailsUpdateResponseDto contains all the response parameters which will be returned as result of the transactionDetail, tlwpGenericInserttransactionDetail endpoint respectively. It is the return type of that TransactionDetailsUpdateResponseDto method.

 */

import com.teresol.core.api.core_api_tieup.dto.*;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import javax.validation.Valid;
import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import java.util.List;

/**
 * DataAccessTransaction Interface is used for the communication between Core API and DA Microservice
 * @author Mushahid
 * @version 1.0
 * @brief Interface for communication between Core API and DA Microservice Transaction Details
 */
@RegisterRestClient(configKey = "transaction-data-access")
@Path("/transaction")
public interface DataaccessapiTransaction {

    // TIE UP GET - START

    /**
     * getRefNoTransactionDetail is Transaction Microservice endpoint method which call the main Transaction Service method to retrive the data from Databas.
     * @param   transactionDetailRequestDto
     * @return  TransactionDetailResponseDto
     */
    @GET
    @Path("/da_tieupTransactionRespCode")
    @Produces(MediaType.APPLICATION_JSON)
    public List<TransactionDetailResponseDto> getRefNoTransactionDetail(@BeanParam TransactionDetailRequestDto transactionDetailRequestDto);

    // TIE UP GET - END


    // TIE UP PUT - START

    /**
     * fnHremitUpdateTitleFetchDetails is Transaction Microservice endpoint method which call the main Transaction Service method to update the data into Database.
     * @param   hremitRtpsTitleFetchUpdateRequestDto
     * @return  HremitRtpsTitleFetchUpdateResponseDto
     */

    @PUT
    @Path("/da_tieupTitleFetch")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public List<HremitRtpsTitleFetchUpdateResponseDto> fnHremitUpdateTitleFetchDetails(HremitRtpsTitleFetchUpdateRequestDto hremitRtpsTitleFetchUpdateRequestDto);

    // TIE UP PUT - END

    // TIE UP POST - START

    /**
     * insertRtpsActivityLogDetail is Transaction Microservice endpoint method which call the main service method to insert the data into Database.
     *
     * @param transactionDetailPostRequestDto
     * @return List of Response_code TransactionDetailPostResponseDto
     */
    @POST
    @Path("/da_tieupActivityLogDetail")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public List<TransactionDetailPostResponseDto> insertRtpsActivityLogDetail(TransactionDetailPostRequestDto transactionDetailPostRequestDto);

    // TIE UP POST - END

    @GET
    @Path("/da_getEmployeeDetails")
    @Produces(MediaType.APPLICATION_JSON)
    public List<EmployeeDetailResponseDTO> fetchEmployeeInformation(@Valid @BeanParam EmployeeDetailRequestDTO employeeDetailRequestDTO);

    @GET
    @Path("/da_getOrderDetails")
    @Produces(MediaType.APPLICATION_JSON)
    public List<OrderDetailsResponseDTO> fetchOrderInformation(@Valid @BeanParam OrderDetailsRequestDTO orderDetailsRequestDTO);

    @GET
    @Path("/da_getAgentOrdersDetails")
    @Produces(MediaType.APPLICATION_JSON)
    public List<OrderDetailsResponseDTO> fetchAgentOrderDetails(@BeanParam OrderDetailsRequestDTO orderDetailsRequestDTO);

    @PUT
    @Path("/da_updateAgentComAdv")
    @Produces(MediaType.APPLICATION_JSON)
    public List<CommissionUpdateResDTO> updateComAdv(@Valid CommissionUpdateReqDTO commissionUpdateReqDTO);

    @PUT
    @Path("/da_updateAgentComm")
    @Produces(MediaType.APPLICATION_JSON)
    public List<CommissionUpdateResDTO> updateAgentComm(@Valid CommissionUpdateReqDTO commissionUpdateReqDTO);

    @GET
    @Path("/da_getCustomerDetails")
    @Produces(MediaType.APPLICATION_JSON)
    public List<CustomerDetailResponseDTO> getCustomerInformation(@Valid @BeanParam CustomerDetailRequestDTO customerDetailRequestDTO);
}
