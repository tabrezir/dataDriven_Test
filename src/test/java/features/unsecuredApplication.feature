Feature: Unsecured Application

#  Scenario: Create application using row 1 data
#    When User completes unsecured application using excel "D:\QA\IntelliJ\cucumber_project\src\test\resources\extracted_data.xlsx" sheet "Sheet1" row 1

  Scenario Outline: Create application using row and column
    When User completes unsecured application with <dataset>
    Examples:
      | dataset |
      | 1       |
      | 2       |




