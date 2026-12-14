package dev.reuise.core.accordion;
public interface CoreAccordionItemFeatures {
    boolean isExpanded();

    CoreAccordionItemFeatures setExpanded(Boolean expanded);

    boolean isToggleAtEnd();

    CoreAccordionItemFeatures setToggleAtEnd(Boolean toggleAtEnd);

    boolean isHeadingLabel();

    CoreAccordionItemFeatures setHeadingLabel(Boolean headingLabel);

    Integer getLabelFontWeight();

    CoreAccordionItemFeatures setLabelFontWeight(Integer labelFontWeight);
}
