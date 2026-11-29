Feature: Find an item in the demo catalog
  # Illustrative specification; step bindings and a runner are not included.
  Scenario: Search returns the expected item
    Given the demo catalog is open
    When I search for "Sample Item"
    Then a result with identifier "sample-item" is visible
