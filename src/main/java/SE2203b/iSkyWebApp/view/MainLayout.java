package SE2203b.iSkyWebApp.view;

import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.router.RouterLink;

public class MainLayout extends AppLayout {

    public MainLayout() {
        H1 title = new H1("iSky Airline Portal");
        title.getStyle()
                .set("font-size", "var(--lumo-font-size-xl)")
                .set("margin", "0")
                .set("padding", "0 1em");

        Tabs tabs = new Tabs();
        tabs.add(
                createTab("Booking", FlightView.class),
                createTab("Query Flight Status", QueryFlightStatusView.class),
                createTab("Query Ticket Status", QueryTicketStatusView.class),
                createTab("Confirm Passenger Ticket", ConfirmPassengerTicketView.class)
        );

        HorizontalLayout header = new HorizontalLayout(title, tabs);
        header.setAlignItems(FlexComponent.Alignment.CENTER);
        header.setWidthFull();

        addToNavbar(header);
    }

    private Tab createTab(String label, Class<? extends com.vaadin.flow.component.Component> viewClass) {
        RouterLink link = new RouterLink(viewClass);
        link.add(new Span(label));
        return new Tab(link);
    }
}
