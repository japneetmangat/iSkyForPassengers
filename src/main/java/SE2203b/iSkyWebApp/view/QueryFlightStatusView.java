package SE2203b.iSkyWebApp.view;

import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route(value = "query-flight-status", layout = MainLayout.class)
@PageTitle("Query Flight Status | iSky Airline Portal")
public class QueryFlightStatusView extends VerticalLayout {

    public QueryFlightStatusView() {
        add(new H2("Coming soon..."));
    }
}
