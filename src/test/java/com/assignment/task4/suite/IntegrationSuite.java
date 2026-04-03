package com.assignment.task4.suite;

import org.junit.platform.suite.api.IncludeTags;
import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectPackages("com.assignment.task4")
@IncludeTags("integration")
public class IntegrationSuite {
}
