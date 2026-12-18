package com.example.app.components.ui;

import com.vaadin.flow.component.Component;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.html.H2;

public class SectionCard extends Div {

  public SectionCard(String title, Component... children) {
    addClassNames(
        "flex",
        "flex-col",
        "gap-4",
        "rounded-2xl",
        "border",
        "border-slate-200",
        "bg-white",
        "p-6",
        "shadow-sm",
        "dark:border-slate-800",
        "dark:bg-slate-900");

    H2 heading = new H2(title);
    heading.addClassNames("text-lg", "font-semibold", "tracking-tight");

    add(heading);
    add(children);
  }
}
