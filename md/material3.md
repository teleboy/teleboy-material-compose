# Jetpack Compose Material 3 Component Showcase App

## Overview

There are 2 applications for mobile and tv using **Jetpack Compose** that serves as a **UI component showcase/design system playground** based on **Material 3**.

The application should act as a visual reference for both:
- Mobile applications
- Android TV applications

The goal is to compare and align our existing Figma design guidelines with Material 3 components while also validating component behavior across different interaction models, including **touch** and **focus-based TV navigation**.

The app should focus purely on the **presentation layer** and UI components. No business logic, backend integration, or complex state handling is required.

---

# Goals

- Explore how our current design system maps to Material 3
- Create reusable Compose UI components
- Validate UI consistency between Figma and implementation
- Support both mobile and Android TV interaction patterns
- Validate focus behavior for TV environments
- Establish a reusable foundation for future design system components

---

# Technical Requirements

## Platform
- Android
- Android TV compatibility should be considered from the beginning

## UI Framework
- Jetpack Compose

## Design System
- Material 3

## Architecture
- Simple and lightweight
- UI-focused only
- No business/domain/data layers required
- No networking/database implementation
- Minimal or no navigation complexity

---

# Core Requirements

## 1. Material 3 Component Showcase

The app should contain showcase sections for Material 3 components and their variants.

Each component should demonstrate:
- Default state
- Disabled state
- Pressed state
- Selected state
- Focused state (important for TV)
- Hovered state where applicable
- Different sizes/variants

---

# TV Focus Support (Important)

Since the design system will also be used for Android TV applications, all interactive components should properly demonstrate and support:

- Focused states
- Focus indicators
- Focus scaling/animations if applicable
- Focus borders/glows/shadows
- D-pad navigation compatibility
- Readability from TV distance

Components should visually communicate:
- Focused
- Unfocused
- Selected + Focused
- Disabled + Focused (if applicable)

The focus behavior should closely match the TV design guidelines defined in Figma.

---

# Theme System (Essential)

A proper Material 3 theme setup is required.

The app should include centralized definitions for:

## Colors
Define and organize:
- Primary
- Secondary
- Tertiary
- Background
- Surface
- Error
- Outline
- Focus colors
- Disabled colors
- TV-specific focus colors if needed

The goal is to compare the Figma color palette against Material 3 tokens.

---

## Typography
Typography configuration is essential.

Define:
- Font family
- Font weights
- Font sizes
- Line heights
- Letter spacing

Include mappings for:
- Headlines
- Titles
- Body text
- Labels

Typography should also consider:
- TV readability
- Larger screen viewing distance
- Accessibility

---

## Shapes
Define reusable shape tokens:
- Small
- Medium
- Large
- Extra large

Match corner radius values from Figma as closely as possible.

---

# Components to Include

## Buttons
Examples:
- Filled Button
- Tonal Button
- Outlined Button
- Text Button
- Elevated Button
- Icon Button

States:
- Default
- Focused
- Disabled
- Pressed
- Selected

---

## Chips
Examples:
- Assist Chip
- Filter Chip
- Suggestion Chip
- Input Chip

States:
- Selected
- Unselected
- Focused
- Disabled

---

## Badges
Include:
- Simple badges
- Number badges
- Badge with icons

---

## Cards
Include:
- Elevated Cards
- Filled Cards
- Outlined Cards

Variations:
- Image cards
- Action cards
- Text cards
- TV-style focus cards

TV card focus behavior is especially important:
- Scaling
- Border/elevation changes
- Shadow changes
- Smooth focus transitions

---

## Input Components
Examples:
- TextField
- OutlinedTextField
- Search bars

---

## Selection Controls
Examples:
- Checkbox
- Radio button
- Switch

---

## Navigation Components
Examples:
- Navigation Bar
- Tabs
- Navigation Rail
- TV menu/navigation patterns if applicable

---

## Feedback Components
Examples:
- Snackbar
- Dialog
- Progress indicators

---

# Design Matching

A Figma design guideline link has been provided:

https://www.figma.com/design/cQVrEYHSsvxQ3SfeW92jYr/Stylguide-Teleboy?node-id=0-1&t=u1sK6ZVDX7MWOye3-1

The implementation should compare Material 3 components against Figma and align:
- Colors
- Typography
- Spacing
- Elevation
- Component sizing
- Corner radius
- Interaction states
- Focus states
- TV-specific styling

Where exact Material 3 equivalents do not exist, the closest possible implementation should be used.

---

# Theme Architecture

The project should include a proper reusable theme structure:

- `Color.kt`
- `Typography.kt`
- `Shape.kt`
- `Theme.kt`

The theme should expose reusable Material 3 tokens and support:
- Light theme
- Dark theme
- TV-focused styling extensions if needed

---

# App Structure

Suggested structure:

- Theme Showcase
- Typography Showcase
- Color Palette Showcase
- Buttons Section
- Chips Section
- Cards Section
- Inputs Section
- Navigation Components Section

The app should be scrollable and easy to visually inspect.

Reusable composables should be preferred.

---

# Important Notes

- Focus handling is critical due to Android TV usage
- Material 3 should be used as the base design system
- Existing Figma guidelines should be treated as the source of truth
- The application should act as a visual playground/reference implementation
- Logic should be kept minimal and UI-focused only

---

# Non-Goals

The following are intentionally out of scope:
- Backend integration
- API calls
- Persistence/database
- Authentication
- Business logic
- Analytics
- Production-ready architecture

---

# Expected Outcome

A lightweight Jetpack Compose application that:

- Demonstrates Material 3 components
- Matches the provided Figma design system
- Supports both mobile and Android TV UI patterns
- Properly demonstrates focus states for TV usage
- Defines reusable themes, colors, typography, and shapes
- Can later evolve into a shared design system/component library

---

# References

- Material 3 in Jetpack Compose:
  https://developer.android.com/develop/ui/compose/designsystems/material3

- Material Design:
  https://m3.material.io/

- Figma Design System:
  https://www.figma.com/design/cQVrEYHSsvxQ3SfeW92jYr/Stylguide-Teleboy?node-id=0-1&t=u1sK6ZVDX7MWOye3-1
