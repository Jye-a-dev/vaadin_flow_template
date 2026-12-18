package com.example.app.views;

import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.applayout.DrawerToggle;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Layout;
import com.vaadin.flow.router.RouterLink;

@Layout
public class MainLayout extends AppLayout {

  public MainLayout() {
    H1 brand = new H1("Vaadin Flow 25");
    brand.addClassNames("text-base", "font-semibold", "tracking-tight");

    HorizontalLayout header = new HorizontalLayout(new DrawerToggle(), brand);
    header.setDefaultVerticalComponentAlignment(FlexComponent.Alignment.CENTER);
    header.setWidthFull();
    header.addClassNames("px-4", "py-2");
    addToNavbar(header);

    RouterLink homeLink = new RouterLink("Tasks", HomeView.class);
    RouterLink aboutLink = new RouterLink("About", AboutView.class);

    VerticalLayout nav = new VerticalLayout(homeLink, aboutLink);
    nav.setPadding(true);
    nav.setSpacing(true);
    addToDrawer(nav);
  }
}
