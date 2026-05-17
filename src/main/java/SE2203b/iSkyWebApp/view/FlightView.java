package SE2203b.iSkyWebApp.view;

import SE2203b.iSkyWebApp.domain.Flight;
import SE2203b.iSkyWebApp.domain.Passenger;
import SE2203b.iSkyWebApp.domain.Reservation;
import SE2203b.iSkyWebApp.service.FlightService;
import SE2203b.iSkyWebApp.service.PassengerService;
import SE2203b.iSkyWebApp.service.ReservationService;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.button.ButtonVariant;
import com.vaadin.flow.component.datepicker.DatePicker;
import com.vaadin.flow.component.dialog.Dialog;
import com.vaadin.flow.component.grid.Grid;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.icon.Icon;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.data.value.ValueChangeMode;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

import java.time.LocalDate;

@Route(value = "", layout = MainLayout.class)
@PageTitle("Booking | iSky Airline Portal")
public class FlightView extends VerticalLayout {

    private final FlightService flightService;
    private final PassengerService passengerService;
    private final ReservationService reservationService;

    private final Grid<Flight> grid = new Grid<>(Flight.class, false);
    private final TextField searchField = new TextField();

    public FlightView(FlightService flightService,
                      PassengerService passengerService,
                      ReservationService reservationService) {
        this.flightService = flightService;
        this.passengerService = passengerService;
        this.reservationService = reservationService;

        setSizeFull();
        setPadding(true);
        setSpacing(true);

        add(new H2("Flights Management"));
        add(buildSearchBar());
        add(buildGrid());

        refreshGrid(null);
    }

    private HorizontalLayout buildSearchBar() {
        searchField.setPlaceholder("Search by destination...");
        searchField.setPrefixComponent(new Icon(VaadinIcon.SEARCH));
        searchField.setClearButtonVisible(true);
        searchField.setValueChangeMode(ValueChangeMode.LAZY);
        searchField.addValueChangeListener(e -> refreshGrid(e.getValue()));
        searchField.setWidth("300px");

        return new HorizontalLayout(searchField);
    }

    private Grid<Flight> buildGrid() {
        grid.addColumn(Flight::getFlightNumber).setHeader("Flight No").setSortable(true);
        grid.addColumn(Flight::getOrigin).setHeader("Origin").setSortable(true);
        grid.addColumn(Flight::getDestination).setHeader("Destination").setSortable(true);
        grid.addColumn(Flight::getDepartureTime).setHeader("Departure");
        grid.addColumn(Flight::getArrivalTime).setHeader("Arrival");
        grid.addColumn(f -> f.getLaunchDate() != null ? f.getLaunchDate().toString() : "")
                .setHeader("Launch Date");
        grid.addComponentColumn(flight -> {
            Button bookBtn = new Button("Book this flight");
            bookBtn.addThemeVariants(ButtonVariant.LUMO_PRIMARY, ButtonVariant.LUMO_SMALL);
            bookBtn.addClickListener(e -> openBookingDialog(flight));
            return bookBtn;
        }).setHeader("");

        grid.setSizeFull();
        return grid;
    }

    private void refreshGrid(String destination) {
        grid.setItems(flightService.searchByDestination(destination));
    }

    private void openBookingDialog(Flight flight) {
        Dialog dialog = new Dialog();
        dialog.setHeaderTitle("Create Reservation");

        TextField nameField = new TextField("Passenger Name");
        nameField.setWidthFull();
        nameField.setRequired(true);

        TextField emailField = new TextField("Email address");
        emailField.setWidthFull();
        emailField.setRequired(true);

        DatePicker travelDatePicker = new DatePicker("Travel Date");
        travelDatePicker.setWidthFull();
        travelDatePicker.setRequired(true);

        VerticalLayout formLayout = new VerticalLayout(nameField, emailField, travelDatePicker);
        formLayout.setPadding(false);
        formLayout.setSpacing(true);
        formLayout.setWidth("350px");
        dialog.add(formLayout);

        Button saveBtn = new Button("Save", e -> {
            String name = nameField.getValue().trim();
            String email = emailField.getValue().trim();
            LocalDate travelDate = travelDatePicker.getValue();

            if (name.isEmpty() || email.isEmpty() || travelDate == null) {
                Notification.show("Please fill in all fields.", 3000, Notification.Position.MIDDLE);
                return;
            }

            Passenger passenger = new Passenger();
            passenger.setName(name);
            passenger.setEmail(email);
            passenger.setRegisterDate(LocalDate.now());
            passenger = passengerService.save(passenger);

            Reservation reservation = new Reservation();
            reservation.setFlight(flight);
            reservation.setPassenger(passenger);
            reservation.setTravelDate(travelDate);
            reservationService.save(reservation);

            dialog.close();

            Notification success = new Notification(
                    "Reservation created for " + name + " on flight " + flight.getFlightNumber(),
                    3000, Notification.Position.BOTTOM_START);
            success.addThemeVariants(NotificationVariant.LUMO_SUCCESS);
            success.open();
        });
        saveBtn.addThemeVariants(ButtonVariant.LUMO_PRIMARY);

        Button cancelBtn = new Button("Cancel", e -> dialog.close());

        dialog.getFooter().add(cancelBtn, saveBtn);
        dialog.open();
    }
}
