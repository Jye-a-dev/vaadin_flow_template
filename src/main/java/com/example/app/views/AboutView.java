package com.example.app.views;

import com.example.app.components.ui.SectionCard;
import com.example.app.config.EnvConfig;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

@Route(value = "about", layout = MainLayout.class)
@PageTitle("About | Vaadin Flow 25 Template")
public class AboutView extends Div {

  public AboutView() {
    addClassNames("mx-auto", "flex", "w-full", "max-w-3xl", "flex-col", "gap-6", "p-6");

    Paragraph appUrl = new Paragraph("APP_URL: " + EnvConfig.get("APP_URL"));
    Paragraph apiUrl = new Paragraph("API_BASE_URL: " + EnvConfig.get("API_BASE_URL"));
    Paragraph port = new Paragraph("PORT: " + EnvConfig.get("PORT"));

    add(new SectionCard("Environment Configuration", appUrl, apiUrl, port));
  }
}
