export const dashboardConfigs = {
    branch: {
        isBranch: true,
        subtitle: "Branch activity overview",

        stats: [
            {
                title: "Total Generated Leads",
                key: "totalGeneratedLeads",
                value: 0,
                icon: "▣",
                accent: "#00843D"
            },
            {
                title: "Total Assign Leads",
                key: "totalAssignedLeads",
                value: 0,
                icon: "☏",
                accent: "#2E8B57",
                route: { branch: "create-activity" }
            },
            {
                title: "Closed Leads",
                key: "closedLeads",
                value: 0,
                icon: "☑",
                accent: "#39836b"
            },
            {
                title: "Convert To Client",
                key: "convertedLeads",
                value: 0,
                icon: "✓",
                accent: "#006B3F",
                route: { branch: "view-report" }
            },
            {
                title: "Under Follow Up",
                key: "leadsUnderFollowUp",
                value: 0,
                icon: "☏",
                accent: "#2E8B57",
                route: { branch: "create-activity" }
            },
            {
                title: "New Leads",
                key: "newLeads",
                value: 0,
                icon: "☏",
                accent: "#00843D",
                route: { branch: "view-report" }
            }
        ],

        calls: [],
        emails: [],
        visits: [],
        leadSources: [],
        leadStatuses: [],
        SearchButton: { label: "Search" },
        footer: ""
    },

    helpdesk: {
        isBranch: false,
        subtitle: "Help desk overview",

        stats: [
            {
                title: "Total Generated Leads",
                key: "totalGeneratedLeads",
                value: 0,
                icon: "▣",
                accent: "#00843D"
            },
            {
                title: "Total Assign Leads",
                key: "totalAssignedLeads",
                value: 0,
                icon: "☏",
                accent: "#2E8B57",
                route: { helpdesk: "view-report" }
            },
            {
                title: "Closed Leads",
                key: "closedLeads",
                value: 0,
                icon: "☑",
                accent: "#39836b"
            },
            {
                title: "Convert To Client",
                key: "convertedLeads",
                value: 0,
                icon: "✓",
                accent: "#006B3F",
                route: { helpdesk: "view-report" }
            },
            {
                title: "Under Follow Up",
                key: "leadsUnderFollowUp",
                value: 0,
                icon: "☏",
                accent: "#2E8B57",
                route: { helpdesk: "view-report" }
            },
            {
                title: "New Leads",
                key: "newLeads",
                value: 0,
                icon: "☏",
                accent: "#00843D",
                route: { helpdesk: "view-report" }
            }
        ],

        leadSources: [],
        leadStatuses: [],
        footer: ""
    }
};