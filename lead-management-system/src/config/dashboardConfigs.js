export const dashboardConfigs ={
    branch:{
         isBranch: true,
            subtitle: "Branch activity overview",
            stats: [
              { title: "Total Generated Leads", value: 30, icon: "▣", accent: "#315f88" },
              {
                title: "Total Assign Leads",
                value: 15,
                icon: "☏",
                accent: "#4d789b",
                route: { branch: "create-activity"},
              },
              { title: "Closed Leads", value: 4, icon: "☑", accent: "#39836b" },
              {
                title: "Convert To Client",
                value: 3,
                icon: "✓",
                accent: "#39836b",
                route: { branch: "view-report"},
              },
              {
                title: "Under Follow Up",
                value: 1,
                icon: "☏",
                accent: "#c18a3d",
                route: { branch: "create-activity" },
              },
              {
                title: "New Leads",
                value: 7,
                icon: "☏",
                accent: "#4d789b",
                route: { branch: "view-report" },
              },
            ],
            calls: [],
            emails: [],
            visits: [],
            leadSources: [],
            leadStatuses: [],
            SearchButton: { label: "Search" },
            footer: ""
    },
    helpdesk:{
           isBranch: false,
            subtitle: "Help desk overview",
            stats: [
          { title: "Total Generated Leads", value: 30, icon: "▣", accent: "#315f88" },
          {
            title: "Total Assign Leads",
            value: 15,
            icon: "☏",
            accent: "#4d789b",
            route: { helpdesk: "view-report" },
          },
          { title: "Closed Leads", value: 4, icon: "☑", accent: "#39836b" },
          {
            title: "Convert To Client",
            value: 3,
            icon: "✓",
            accent: "#39836b",
            route: { helpdesk: "view-report" },
          },
          {
            title: "Under Follow Up",
            value: 1,
            icon: "☏",
            accent: "#c18a3d",
            route: { helpdesk: "view-report" },
          },
          {
            title: "New Leads",
            value: 7,
            icon: "☏",
            accent: "#4d789b",
            route: { helpdesk: "view-report" },
          },
        ],
            leadSources: [],
            leadStatuses: [],
            footer: ""
    }
}