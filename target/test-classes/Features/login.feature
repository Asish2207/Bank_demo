Feature:To login with correct username and password

Background:
Scenario:
Given ParaBank site is opened
Scenario Outline:login with different credentials
When I login with "<username>" and "<password>"
Then i should login with "<result>"

Examples:
|username |password |result |
|Akash A |akash123 |success |
|user |euiwe |failure |