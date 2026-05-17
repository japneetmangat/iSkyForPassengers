package SE2203b.iSkyWebApp.view;

import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route(value = "query-ticket-status", layout = MainLayout.class)
@PageTitle("Query Ticket Status | iSky Airline Portal")
public class QueryTicketStatusView extends VerticalLayout {

    public QueryTicketStatusView() {
        add(new H2("Coming soon..."));
    }
}
