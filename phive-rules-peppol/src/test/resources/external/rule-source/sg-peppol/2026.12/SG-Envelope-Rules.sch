<?xml version="1.0" encoding="UTF-8"?>

<schema xmlns="http://purl.oclc.org/dsdl/schematron"
    queryBinding="xslt2"
    schemaVersion="iso">
  <title>Compliance rules for OpenPeppol Business Message Envelope (SBDH) enveloping Singapore BIS Billing 3.0 and PINT SG Billing</title>
  <ns uri="http://www.unece.org/cefact/namespaces/StandardBusinessDocumentHeader" prefix="p1"/>
  <ns uri="urn:oasis:names:specification:ubl:schema:xsd:CommonBasicComponents-2" prefix="cbc" />
  <ns uri="urn:oasis:names:specification:ubl:schema:xsd:CommonAggregateComponents-2" prefix="cac" />


  <let name="customizationID" value="normalize-space(/p1:StandardBusinessDocument/*/cbc:CustomizationID)"/>
  <let name="profileID"       value="normalize-space(/p1:StandardBusinessDocument/*/cbc:ProfileID)"/>
  <!-- Singapore BIS Billing 3.0, PINT SG Billing, and the Peppol BIS Billing 3.0 they build on -->
  <let name="isBilling" value="
      ($customizationID = 'urn:cen.eu:en16931:2017#conformant#urn:fdc:peppol.eu:2017:poacc:billing:international:sg:3.0' and
       $profileID       = 'urn:fdc:peppol.eu:2017:poacc:billing:01:1.0')
      or
      ($customizationID = 'urn:peppol:pint:billing-1@sg-1' and
       $profileID       = 'urn:peppol:bis:billing')
      or
      ($customizationID = 'urn:cen.eu:en16931:2017#compliant#urn:fdc:peppol.eu:2017:poacc:billing:3.0' and
       $profileID       = 'urn:fdc:peppol.eu:2017:poacc:billing:01:1.0')
      or
      ($customizationID = 'urn:cen.eu:en16931:2017#compliant#urn:fdc:peppol.eu:2017:poacc:billing:3.0' and
       $profileID       = 'urn:peppol:bis:billing_with_response')
  "/>

  <pattern>
    <!-- Receiver = AccountingCustomerParty -->
    <rule context="/p1:StandardBusinessDocument/p1:StandardBusinessDocumentHeader/p1:Receiver/p1:Identifier[$isBilling]">
      <assert id="BR-SBDH-1" test="lower-case(normalize-space(.)) = lower-case(concat(normalize-space(/p1:StandardBusinessDocument/*/cac:AccountingCustomerParty/cac:Party/cbc:EndpointID/@schemeID), ':', normalize-space(/p1:StandardBusinessDocument/*/cac:AccountingCustomerParty/cac:Party/cbc:EndpointID)))" flag="warning">
		[BR-SBDH-1]-When a BIS Invoice or CreditNote message is enveloped, the value of the SBDH element Receiver/Identifier SHALL match the Party/EndpointID element value of the receiver party, including the value of its schemeID attribute.
      </assert>
    </rule>
    <!-- Sender = AccountingSupplierParty -->
    <rule context="/p1:StandardBusinessDocument/p1:StandardBusinessDocumentHeader/p1:Sender/p1:Identifier[$isBilling]">
      <assert id="BR-SBDH-2" test="lower-case(normalize-space(.)) = lower-case(concat(normalize-space(/p1:StandardBusinessDocument/*/cac:AccountingSupplierParty/cac:Party/cbc:EndpointID/@schemeID), ':', normalize-space(/p1:StandardBusinessDocument/*/cac:AccountingSupplierParty/cac:Party/cbc:EndpointID)))" flag="warning">
		[BR-SBDH-2]-When a BIS Invoice or CreditNote message is enveloped, the value of the SBDH element Sender/Identifier SHALL match the Party/EndpointID element value of the sender party, including the value of its schemeID attribute.
      </assert>
    </rule>
  </pattern>

</schema>
