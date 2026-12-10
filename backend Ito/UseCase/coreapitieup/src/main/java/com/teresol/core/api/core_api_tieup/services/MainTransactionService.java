package com.teresol.core.api.core_api_tieup.services;

/** Transaction Core API Webclients
    * DataaccessapiTransaction:                        DataaccessapiTransaction is the interface which is used to connect the Transaction Core API with Transaction DataAccess Microservice.
    * DataaccessTransactionStatusDetail:               DataaccessTransactionStatusDetail is the interface which is used to connect the Transaction Status Detail Core API with Transaction Status Detail DataAccess Microservice.
 */

import com.teresol.core.api.core_api_tieup.dto.*;
import com.teresol.core.api.core_api_tieup.webclient.DataaccessapiTransaction;


/**
 * All the built-in classes imports :
 *
 * rest.client.inject.RestClient:        RestClient is used to initiate  DataAccessTransactionStatusDetail, DataAccessApiTransaction as Rest Clients.
 * enterprise.context.RequestScoped:     Define the scope of the classes instance in the project. (class instance will be destroyed and leave the memory when the request is completed.)
 * javax.inject.Inject:                  Inject is used to inject DataAccessTransactionStatusDetail and DataAccessApiTransaction classes to perform the functionality of these classes.
 * java.util.List                        List of Dtos is returned so List is imported.
 */

import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.jboss.logging.Logger;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.validation.Valid;
import java.util.ArrayList;
import java.util.List;

/**
 * MainTransactionService contains the all the methods of the transactions API endpoints methods which call all the methods of RestClient interface.
 * Service Names: MainTransactionService.java
 * Calling Classes: DataaccessapiTransaction.java,DataaccessTransactionStatusDetail.java

 * @author      Minhaj
 * @version     1.0
 * @return      Final Resultset in form of ResponseDto.
 */


/** Defining the scope of MainTransactionService class in the project. */

@RequestScoped
public class MainTransactionService {
    @Inject
    Logger logger;

    /**Injection and declaration of DataaccessapiTransaction object as RestClient*/
    @Inject
    @RestClient
    DataaccessapiTransaction dataaccessapiTransactionObj;


    /**Method declared to implement core logic on input data and pass through interface object to method */
    public List<TransactionDetailResponseDto> getRefNoTransactionDetail(TransactionDetailRequestDto transactionDetailRequestDto)
    {
        return dataaccessapiTransactionObj.getRefNoTransactionDetail(transactionDetailRequestDto);
    }


    // RTPS APPLICATION
    /**Method declared to implement core logic on input data and pass through interface object to method */
    public List<HremitRtpsTitleFetchUpdateResponseDto> fnHremitUpdateTitleFetchDetails(HremitRtpsTitleFetchUpdateRequestDto hremitRtpsTitleFetchUpdateRequestDto)
    {
        return dataaccessapiTransactionObj.fnHremitUpdateTitleFetchDetails(hremitRtpsTitleFetchUpdateRequestDto);
    }

    /**Method declared to implement core logic on input data and pass through interface object to method */
    public List<TransactionDetailPostResponseDto> insertRtpsActivityLogDetail(TransactionDetailPostRequestDto transactionDetailPostRequestDto)
    {
        return dataaccessapiTransactionObj.insertRtpsActivityLogDetail(transactionDetailPostRequestDto);
    }

    public List<OrderDetailsResponseDTO> getOrderDetails(OrderDetailsRequestDTO orderDetailsRequestDTO) {
        return dataaccessapiTransactionObj.fetchOrderInformation(orderDetailsRequestDTO);
    }

    public List<EmployeeDetailResponseDTO> getEmployeeDetail(EmployeeDetailRequestDTO employeeDetailRequestDTO) {
        return dataaccessapiTransactionObj.fetchEmployeeInformation(employeeDetailRequestDTO);
    }

    public List<OrderDetailsResponseDTO> getAgentOrderDetails(OrderDetailsRequestDTO orderDetailsRequestDTO) {
        return dataaccessapiTransactionObj.fetchAgentOrderDetails(orderDetailsRequestDTO);
    }

    public List<CommissionUpdateResDTO> fnUpdateAgentCommAdv(CommissionUpdateReqDTO commissionUpdateReqDTO) {
        return dataaccessapiTransactionObj.updateComAdv(commissionUpdateReqDTO);
    }

    public List<CommissionUpdateResDTO> fnUpdateAgentComm(CommissionUpdateReqDTO commissionUpdateReqDTO) {
        return dataaccessapiTransactionObj.updateAgentComm(commissionUpdateReqDTO);
    }

    public List<CustomerDetailResponseDTO> getCustomerInformation(CustomerDetailRequestDTO customerDetailRequestDTO) {
        return dataaccessapiTransactionObj.getCustomerInformation(customerDetailRequestDTO);
    }
}
