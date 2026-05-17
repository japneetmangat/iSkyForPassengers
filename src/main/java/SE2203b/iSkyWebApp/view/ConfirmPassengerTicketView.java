package SE2203b.iSkyWebApp.view;

import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route(value = "confirm-passenger-ticket", layout = MainLayout.class)
@PageTitle("Confirm Passenger Ticket | iSky Airline Portal")
public class ConfirmPassengerTicketView extends VerticalLayout {

    public ConfirmPassengerTicketView() {
        add(new H2("Coming soon..."));
    }
}
