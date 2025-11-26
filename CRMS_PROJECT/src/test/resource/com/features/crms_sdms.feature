Feature: As I am user i want to login with valid credentials 

  Background: login the CRMS Application
    Given User enter url in chrome browser
    When User enter email and click on continue
    When User enter password and click on continue

  #_____________________________________________Geography Section_______________________________________________
  #Scenario: Verify add Geography section
  #When User can check the SDMS Section and click on SDMS section
  #Then User can check data setups section and click on Data Setups section
  #Then User can check the side nav bar and click on side nav bar
  #Then User can check Geography section and click on Geography section and check the title
  #And User can check the add btn and click on add button in Geography section
  #Then User can click on country field and select value from value help
  #Then User can click on Region field and select value from value help
  #Then User enter text in city field
  #And User click on save button
  #Scenario: Verify submitted geography record is visible
  #When User can check the SDMS Section and click on SDMS section
  #Then User can check data setups section and click on Data Setups section
  #Then User can check the side nav bar and click on side nav bar
  #Then User can check Geography section and click on Geography section and check the title
  #Then User can check the submitted record and click on submitted record
  #When User can edit text in city field
  #And User click on save button
  #Then User can check updated Geography record
  #Then User can check the Status is Active
  #____________________________________________ EMPLOYEE SECTION ____________________________________________
  #Scenario: Verify add Employee Section
  #When User can check the SDMS Section and click on SDMS section
  #Then User can check data setups section and click on Data Setups section
  #Then User can check the side nav bar and click on side nav bar
  #And  User can check Employee section and click on employee section
  #And  User can check the add btn and click on add button
  #When User enter text in Employee code field
  #When User enter text in Employee name field
  #When User enter text in Role field
  #Then User click on department field and select value from dropdown
  #When User enter text in mobile number field
  #When User enter text in email id field
  #Then User can select start date from datepicker
  #Then User can select end date from datepicker
  #And User click on save button
  #Scenario: Verify Submitted Employee record is visible
  #When User can check the SDMS Section and click on SDMS section
  #Then User can check data setups section and click on Data Setups section
  #Then User can check the side nav bar and click on side nav bar
  #Then User can check Employee section and click on employee section
  #Then User can check submitted employee record is visible and click on record
  #And User click on edit button and edit employee details
  #And User click on save button
  #Then User can check the updated employee record
  #Then user can check the status in employee section
  #____________________________________________SERVICE CATEGORY____________________________________________
  #Scenario: Verify add Service category section
  #When User can check the SDMS Section and click on SDMS section
  #Then User can check data setups section and click on Data Setups section
  #Then User can check the side nav bar and click on side nav bar
  #Then User can check the Service Category section and click on Service Category Section
  #And User click on add button and enter deatils in service category and click on save button
  
  #Scenario: Verify Edit Service Category record
  #When User can check the SDMS Section and click on SDMS section
  #Then User can check data setups section and click on Data Setups section
  #Then User can check the side nav bar and click on side nav bar
  #Then User can check the Service Category section and click on Service Category Section
  #Then User can check the submitted service category record is visible and click on record
  #And User click on edit button and edit service category details
  #And User click on save button
  #Then User can check the updated service category description is visible
  #Then User can check the status in service category description
  #____________________________________________Site Services____________________________________________
  #Scenario: Verify add site services section
  #When User can check the SDMS Section and click on SDMS section
  #Then User can check data setups section and click on Data Setups section
  #Then User can check the side nav bar and click on side nav bar
  #Then User can check the Site Service section and click on Site Service Section
  #And  User can check the add btn and click on add button
  #When User click on service category field and select value
  #Then User can check service category indicator value service category description and service category indicator description are autopopulated
  #When User enter text in site service id field
  #When User enter text in site service id description field
  #And User click on save button
  #Scenario: Verify user can check the submitted site service record
  #	When User can check the SDMS Section and click on SDMS section
  #	Then User can check data setups section and click on Data Setups section
  #	Then User can check the side nav bar and click on side nav bar
  #	Then User can check the Site Service section and click on Site Service Section
  #When User can check submitted site service record and click on record
  #Then User can click on edit icon and edit site service id description
  #And User click on save button
  #Then User can check the updated site service record
  #Then User can check the status in site service section
  #____________________________________________ DOCUMENT CATEGORY ____________________________________________
  #Scenario: Verify Add Document Category section
  #When User can check the SDMS Section and click on SDMS section
  #Then User can check data setups section and click on Data Setups section
  #Then User can check the side nav bar and click on side nav bar
  #Then User can check document category section click on document category
  #Then User click on add button and enter data in document cateory page and click on save
  #Scenario: Verify user can check the submitted Document category section
  #When User can check the SDMS Section and click on SDMS section
  #Then User can check data setups section and click on Data Setups section
  #Then User can check the side nav bar and click on side nav bar
  #Then User can check document category section click on document category
  #Then User can check the submitted document category section and click on document category
  #Then User can click on edit icon and edit Document category section
  #And User click on save button
  #Then User can check the updated document category section
  #Then User can check the status in document category section
  #____________________________________________ DOCUMENT MAPPING ____________________________________________
  #Scenario: Verify Add Document Mapping Section
  #When User can check the SDMS Section and click on SDMS section
  #Then User can check data setups section and click on Data Setups section
  #Then User can check the side nav bar and click on side nav bar
  #Then User can check the Document Mapping section and click on document mapping
  #And  User can check the add btn and click on add button
  #When User select value from document category valuhelp
  #When User enter text in document name field
  #When User enter text in shortname field
  #When User enter text in remarks field
  #And User click on save button
  #Scenario: Verify Submitted Document Mapping record
    #When User can check the SDMS Section and click on SDMS section
    #Then User can check data setups section and click on Data Setups section
    #Then User can check the side nav bar and click on side nav bar
    #Then User can check the Document Mapping section and click on document mapping
    #Then User can check the submitted record and click on record
    #Then User click on edit icon and edit document mapping section
    #And User click on save button
    #Then User can check the updated document mapping section
    #Then User can check the status in document mapping section

  #____________________________________________ DOCUMENT STATUS ____________________________________________
  #Scenario: Verify Add Document Status section
    #When User can check the SDMS Section and click on SDMS section
    #Then User can check data setups section and click on Data Setups section
    #Then User can check the side nav bar and click on side nav bar
    #Then User can check the Document status section and click on document status
    #And  User can check the add btn and click on add button
    #When User enter data in document status and click on save
    #
    #Scenario: Verify submitted document status section
    #When User can check the SDMS Section and click on SDMS section
    #Then User can check data setups section and click on Data Setups section
    #Then User can check the side nav bar and click on side nav bar
    #Then User can check the Document status section and click on document status
    #Then User can click on submitted record and edit the record
    #Then User can check the updated document status record
    #Then User can check the status in document status section
    
    #____________________________________________ ICD ____________________________________________
    #Scenario: Verify Add ICD Section
    #When User can check the SDMS Section and click on SDMS section
    #Then User can check data setups section and click on Data Setups section
    #Then User can check the side nav bar and click on side nav bar
		#Then User can check the ICD section and click on ICD section
 		#And  User can check the add btn and click on add button
		#When User enter text in input fields in ICD Section
		#Then User click on save button
		
  	#Scenario: Verify Edit ICD Section
  	#When User can check the SDMS Section and click on SDMS section
    #Then User can check data setups section and click on Data Setups section
    #Then User can check the side nav bar and click on side nav bar
    #Then User can check the ICD section and click on ICD section
    #Then User click on submitted ICD record and click on edit icon
    #When User can edit text in input field in ICD Section field
		#Then User click on save button
		#Then User can check the updated ICD Record
		#Then User can check the status in ICD section
    
   #____________________________________________ SPECIALITIES ____________________________________________
     #Scenario: Verify Add Specialities Section
     #When User can check the SDMS Section and click on SDMS section
     #Then User can check data setups section and click on Data Setups section
     #Then User can check the side nav bar and click on side nav bar
     #Then User can check the specialities section and click on specialities section
		 #And  User can check the add btn and click on add button
     #When User enter text in specialities input fields
     #Then User click on save button
     #
     #Scenario: Verify Edit Specialities Section
     #When User can check the SDMS Section and click on SDMS section
     #Then User can check data setups section and click on Data Setups section
     #Then User can check the side nav bar and click on side nav bar
     #Then User can check the specialities section and click on specialities section
     #Then User click on specialitied record and click on edit icon
     #When User can edit text in specialities section
     #Then User click on save button
     #Then User can check the updated specialities record
     #Then User can check the status of specialities record
    
     #____________________________________________ POPULATION GROUP ____________________________________________
      
      #Scenario: Verify Add Population Group Section
      #When User can check the SDMS Section and click on SDMS section
      #Then User can check data setups section and click on Data Setups section
      #Then User can check the side nav bar and click on side nav bar
      #Then User can check the Population Group Section and click on Population Section Group
      #And  User can check the add btn and click on add button
      #When User Enter text in input fields in population group section
      #And User click on save button
      
      #Scenario: Verify Edit Population Group Section
      #When User can check the SDMS Section and click on SDMS section
      #Then User can check data setups section and click on Data Setups section
      #Then User can check the side nav bar and click on side nav bar
      #Then User can check the Population Group Section and click on Population Section Group
      #Then User click on submitted population group record and click on edit icon
      #When User can edit text in population group fields
      #And User click on save button
      #Then User can check the updated population group record
      #Then User can check the status on population group
      
      #____________________________________________ SITE SERVICE CERTIFICATION ____________________________________________
       
      #Scenario: Verify Add Site Serivice certification Section
      #When User can check the SDMS Section and click on SDMS section
      #Then User can check data setups section and click on Data Setups section
      #Then User can check the side nav bar and click on side nav bar
      #Then User can check the Site Serivice certification section and click on Site Serivice certification
      #And  User can check the add btn and click on add button
      #When User enter text in Site Serivice certification input fields
      #And User click on save button
      #
      #Scenario: Verify Edit Site Serivice certification Section
      #When User can check the SDMS Section and click on SDMS section
      #Then User can check data setups section and click on Data Setups section
      #Then User can check the side nav bar and click on side nav bar
      #Then User can check the Site Serivice certification section and click on Site Serivice certification
      #Then User click on submitted Site Serivice certification record and click on edit icon
      #When User can edit text in Site Serivice certification fields
      #And User click on save button
      #Then User can check the updated Site Serivice certification record
      #Then User can check the status on Site Serivice certification
       
      #____________________________________________ EQUIPMENT TYPE ____________________________________________
      #Scenario: Verify Add Equipment Type Section
      #When User can check the SDMS Section and click on SDMS section
      #Then User can check data setups section and click on Data Setups section
      #Then User can check the side nav bar and click on side nav bar
      #Then User can check the Equipment type section and click on Equipment Type
      #And  User can check the add btn and click on add button
      #When User enter test in Equipment type input fields
      #And User click on save button
      
      #Scenario: Verify Edit Equipment Type Section
      #When User can check the SDMS Section and click on SDMS section
      #Then User can check data setups section and click on Data Setups section
      #Then User can check the side nav bar and click on side nav bar
      #Then User can check the Equipment type section and click on Equipment Type
      #Then User click on submitted Equipment Type record and click on Edit
      #When User can Edit the test in Equipment Type fields
      #And User click on save button
      #Then User can check the updated Equipment Type Record
      #Then User can check the status of Equipment Type record
      
      #____________________________________________ EQUIPMENT MAPPING ____________________________________________
      #Scenario: Verify Add Equipment Mapping Section
      #When User can check the SDMS Section and click on SDMS section
      #Then User can check data setups section and click on Data Setups section
      #Then User can check the side nav bar and click on side nav bar
      #Then User can check the Equipment Mapping section and click on Equipment Mapping
      #And User can check the add btn and click on add button
      #When User can enter text in input fields in Equipment Mapping
      #And User click on save button
      
      #Scenario: Verify Edit Equipment Mapping section
      #When User can check the SDMS Section and click on SDMS section
      #Then User can check data setups section and click on Data Setups section
      #Then User can check the side nav bar and click on side nav bar
      #Then User can check the Equipment Mapping section and click on Equipment Mapping
      #Then User click on submitted Equipment Mapping section and click on Edit
      #When User can edit the text in Equipment Mapping fields
      #And User click on save button
      #Then User can check the updated Equipment Mapping record
      #Then User can check the status of Equipment mapping record
      
      #____________________________________________ STUDY PHASE ____________________________________________
      
      #Scenario: Verify Add Study Phase Section
      #When User can check the SDMS Section and click on SDMS section
      #Then User can check data setups section and click on Data Setups section
      #Then User can check the side nav bar and click on side nav bar
      #Then User can check the Study Phase section and click on Study Phase
      #And User can check the add btn and click on add button
      #When User enter text in input fields in Study Phase Section
      #And User click on save button
      
      #Scenario: Verify Edit Study Phase Section
      #When User can check the SDMS Section and click on SDMS section
      #Then User can check data setups section and click on Data Setups section
      #Then User can check the side nav bar and click on side nav bar
      #Then User can check the Study Phase section and click on Study Phase
      #Then User click on submitted study phase record and click on edit icon
      #When User edit the text in study phase values
      #And User click on save button
      #Then User can check the updated study phase record
      #Then User can check the status of Study phase record
      
      #____________________________________________ STUDY SCOPE ____________________________________________
      #Scenario: Verify Add Study Scope Section
      #When User can check the SDMS Section and click on SDMS section
      #Then User can check data setups section and click on Data Setups section
      #Then User can check the side nav bar and click on side nav bar
      #Then User can check the Study Scope section and click on Study Scope
      #And User can check the add btn and click on add button
      #When User enter text in input fields in study scope section
      #And User click on save button
      
      #Scenario: Verify Edit Study Scope Section
      #When User can check the SDMS Section and click on SDMS section
      #Then User can check data setups section and click on Data Setups section
      #Then User can check the side nav bar and click on side nav bar
      #Then User can check the Study Scope section and click on Study Scope
      #Then User click on submitted study scope record and click on edit icon
      #When User edit text in study scope input fields
      #And User click on save button
      #Then User can check the updated study scope record
      #Then User can check the status of study scope record  
   
      #____________________________________________ RESEARCH PRODUCTS ____________________________________________
      
      #Scenario: Verify Add Research Products Section
      #When User can check the SDMS Section and click on SDMS section
      #Then User can check data setups section and click on Data Setups section
      #Then User can check the side nav bar and click on side nav bar
      #Then User can check the Research Products section and click on Research Products
      #And User can check the add btn and click on add button
      #When User enter text in input fields in Research products section
      #And User click on save button
      
      #Scenario: Verify Edit Research Products Section 
			#When User can check the SDMS Section and click on SDMS section
      #Then User can check data setups section and click on Data Setups section
      #Then User can check the side nav bar and click on side nav bar
      #Then User can check the Research Products section and click on Research Products
      #Then User click on submitted Research products record and click on edit icon
      #When User edit text in Research products input fields
      #And User click on save button
      #Then User can check the updated Research products record
      #Then User can check the status of Research products record
		
		  #____________________________________________ STUDY ROLES ____________________________________________
		
		  #Scenario: Verify Add Research Products Section
      #When User can check the SDMS Section and click on SDMS section
      #Then User can check data setups section and click on Data Setups section
      #Then User can check the side nav bar and click on side nav bar
      #Then User can check the Study Roles section and click on Study Roles
      #And User can check the add btn and click on add button
      #When User enter text in input fields in Study Roles section
      #And User click on save button
      
      #Scenario: Verify Edit Research Products Section 
			#When User can check the SDMS Section and click on SDMS section
      #Then User can check data setups section and click on Data Setups section
      #Then User can check the side nav bar and click on side nav bar
      #Then User can check the Study Roles section and click on Study Roles
      #Then User click on submitted Study Roles record and click on edit icon
      #When User edit text in Study Roles input fields
      #And User click on save button
      #Then User can check the updated Study Roles record
      #Then User can check the status of Study Roles record
    
      #____________________________________________ CR LICENSE TYPE ____________________________________________
      
      #Scenario: Verify Add Cr License Type Section
      #When User can check the SDMS Section and click on SDMS section
      #Then User can check data setups section and click on Data Setups section
      #Then User can check the side nav bar and click on side nav bar
      #Then User can check the Cr License Type section and click on Cr License Type
      #And User can check the add btn and click on add button
      #When User enter text in input fields in Cr License Type section
      #And User click on save button
      
      #Scenario: Verify Edit Cr License Type Section 
			#When User can check the SDMS Section and click on SDMS section
      #Then User can check data setups section and click on Data Setups section
      #Then User can check the side nav bar and click on side nav bar
      #Then User can check the Cr License Type section and click on Cr License Type
      #Then User click on submitted Cr License Type record and click on edit icon
      #When User edit text in Cr License Type input fields
      #And User click on save button
      #Then User can check the updated Cr License Type record
      #Then User can check the status of Cr License Type record
      
      
      #____________________________________________ CR STATUS ____________________________________________
      
      #Scenario: Verify Add Cr Status Section
      #When User can check the SDMS Section and click on SDMS section
      #Then User can check data setups section and click on Data Setups section
      #Then User can check the side nav bar and click on side nav bar
      #Then User can check the Cr Status section and click on Cr Status
      #And User can check the add btn and click on add button
      #When User enter text in input fields in Cr Status section
      #And User click on save button
      #
      #Scenario: Verify Edit Cr License Type Section 
      #When User can check the SDMS Section and click on SDMS section
      #Then User can check data setups section and click on Data Setups section
      #Then User can check the side nav bar and click on side nav bar
      #Then User can check the Cr Status section and click on Cr Status
      #Then User click on submitted Cr Status record and click on edit icon
      #When User edit text in Cr Status input fields
      #And User click on save button
      #Then User can check the updated Cr Status record
      #Then User can check the status of Cr Status record