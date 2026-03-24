Scenario: Send form data
  Given User has login credentials
  When User sends POST request with form-urlencoded body
  Then Response should be success