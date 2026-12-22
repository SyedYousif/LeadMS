package org.acme.dtos;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class branchUserDashboardResponseDTO {

    private Long totalGeneratedLeads;

    private Long totalAssignedLeads;

    private Long closedLeads;

    private Long convertedLeads;

    private Long leadsUnderFollowUp;

    private Long newLeads;

    private Long totalNTBLeads;

    private Long totalETBLeads;

    private Long totalEmployees;

    private Long totalVendorDistributorLeads;



    private List<leadActivityDTO> callActivities;

    private List<leadActivityDTO> emailActivities;

    private List<leadActivityDTO> visitActivities;

    public Long getTotalNTBLeads() {
        return totalNTBLeads;
    }

    public void setTotalNTBLeads(Long totalNTBLeads) {
        this.totalNTBLeads = totalNTBLeads;
    }

    public Long getTotalETBLeads() {
        return totalETBLeads;
    }

    public void setTotalETBLeads(Long totalETBLeads) {
        this.totalETBLeads = totalETBLeads;
    }

    public Long getTotalGeneratedLeads() {
        return totalGeneratedLeads;
    }

    public void setTotalGeneratedLeads(Long totalGeneratedLeads) {
        this.totalGeneratedLeads = totalGeneratedLeads;
    }

    public Long getTotalAssignedLeads() {
        return totalAssignedLeads;
    }

    public void setTotalAssignedLeads(Long totalAssignedLeads) {
        this.totalAssignedLeads = totalAssignedLeads;
    }

    public Long getClosedLeads() {
        return closedLeads;
    }

    public void setClosedLeads(Long closedLeads) {
        this.closedLeads = closedLeads;
    }

    public Long getConvertedLeads() {
        return convertedLeads;
    }

    public void setConvertedLeads(Long convertedLeads) {
        this.convertedLeads = convertedLeads;
    }

    public Long getLeadsUnderFollowUp() {
        return leadsUnderFollowUp;
    }

    public void setLeadsUnderFollowUp(Long leadsUnderFollowUp) {
        this.leadsUnderFollowUp = leadsUnderFollowUp;
    }

    public Long getNewLeads() {
        return newLeads;
    }

    public void setNewLeads(Long newLeads) {
        this.newLeads = newLeads;
    }

    public List<leadActivityDTO> getCallActivities() {
        return callActivities;
    }

    public void setCallActivities(List<leadActivityDTO> callActivities) {
        this.callActivities = callActivities;
    }

    public List<leadActivityDTO> getEmailActivities() {
        return emailActivities;
    }

    public void setEmailActivities(List<leadActivityDTO> emailActivities) {
        this.emailActivities = emailActivities;
    }

    public List<leadActivityDTO> getVisitActivities() {
        return visitActivities;
    }

    public void setVisitActivities(List<leadActivityDTO> visitActivities) {
        this.visitActivities = visitActivities;
    }

    public Long getTotalEmployees() {
        return totalEmployees;
    }

    public void setTotalEmployees(Long totalEmployees) {
        this.totalEmployees = totalEmployees;
    }

    public Long getTotalVendorDistributorLeads() {
        return totalVendorDistributorLeads;
    }

    public void setTotalVendorDistributorLeads(Long totalVendorDistributorLeads) {
        this.totalVendorDistributorLeads = totalVendorDistributorLeads;
    }
}