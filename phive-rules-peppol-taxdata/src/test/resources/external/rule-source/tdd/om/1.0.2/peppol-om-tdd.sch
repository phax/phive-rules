<?xml version="1.0" encoding="UTF-8"?><schema xmlns="http://purl.oclc.org/dsdl/schematron" xmlns:xs="http://www.w3.org/2001/XMLSchema" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" xmlns:pxc="urn:peppol:xslt:custom-function" queryBinding="xslt2">
  <title>OpenPeppol OM TDD Schematron</title>

  <p id="about">
    These are the Schematron rules for the OpenPeppol OM TDD.

    Author:
      Susheel Kumar
  </p>

  <xsl:function name="pxc:genPath" as="xs:string">
    <xsl:param name="node" as="node()"/>
    
    <xsl:sequence select="         string-join(for $ancestor in $node/ancestor-or-self::node()                     return                       if ($ancestor instance of element())                       then concat('/',                                   name($ancestor),                                   if (   count($ancestor/preceding-sibling::*[name() = name($ancestor)]) &gt; 0                                       or count($ancestor/following-sibling::*[name() = name($ancestor)]) &gt; 0)                                   then concat('[', count($ancestor/preceding-sibling::*[name() = name($ancestor)]) + 1, ']')                                   else ''                                   )                       else                         if ($ancestor instance of attribute())                         then concat('/@', name($ancestor))                         else ''                     , '')     "/>
  </xsl:function>
    
  
  <xsl:function name="pxc:sameValue" as="xs:boolean">
    <xsl:param name="tdd" as="item()*"/>
    <xsl:param name="src" as="item()*"/>
    <xsl:sequence select="         if (empty($src)) then empty($tdd)         else if (empty($tdd)) then false()         else normalize-space(string($tdd[1])) = normalize-space(string($src[1]))     "/>
  </xsl:function>

  <xsl:function name="pxc:sameAmount" as="xs:boolean">
    <xsl:param name="tdd" as="item()*"/>
    <xsl:param name="src" as="item()*"/>
    <xsl:sequence select="         if (empty($src)) then empty($tdd)         else if (empty($tdd)) then false()         else if (normalize-space(string($tdd[1])) castable as xs:decimal                  and normalize-space(string($src[1])) castable as xs:decimal)         then xs:decimal(normalize-space(string($tdd[1]))) = xs:decimal(normalize-space(string($src[1])))         else normalize-space(string($tdd[1])) = normalize-space(string($src[1]))     "/>
  </xsl:function>

  <xsl:function name="pxc:sameTime" as="xs:boolean">
    <xsl:param name="tdd" as="item()*"/>
    <xsl:param name="src" as="item()*"/>
    <xsl:variable name="t" select="normalize-space(string($tdd[1]))"/>
    <xsl:variable name="s" select="normalize-space(string($src[1]))"/>
    <xsl:sequence select="         if (empty($src)) then empty($tdd)         else if (empty($tdd)) then false()         else if ($t castable as xs:time and $s castable as xs:time)         then deep-equal(timezone-from-time(xs:time($t)), timezone-from-time(xs:time($s)))              and adjust-time-to-timezone(xs:time($t), ()) = adjust-time-to-timezone(xs:time($s), ())         else $t = $s     "/>
  </xsl:function>

  <ns prefix="cac" uri="urn:oasis:names:specification:ubl:schema:xsd:CommonAggregateComponents-2"/>
  <ns prefix="cbc" uri="urn:oasis:names:specification:ubl:schema:xsd:CommonBasicComponents-2"/>
  <ns prefix="cec" uri="urn:oasis:names:specification:ubl:schema:xsd:CommonExtensionComponents-2"/>
  <ns prefix="pxs" uri="urn:peppol:schema:om-taxdata:1.0"/>
  <ns prefix="inv" uri="urn:oasis:names:specification:ubl:schema:xsd:Invoice-2"/>
  <ns prefix="cn" uri="urn:oasis:names:specification:ubl:schema:xsd:CreditNote-2"/>
  <ns prefix="pxc" uri="urn:peppol:xslt:custom-function"/>
  
  <pattern id="default">
    
    <let name="cl_dtc" value="' S R D '"/>
    <let name="cl_ds" value="' D IP INP '"/>
    <let name="cl_rr" value="' 01 02 '"/>
    
    <let name="cl_currency" value="' AED AFN ALL AMD AOA ARS AUD AWG AZN BAM BBD BDT BHD BIF BMD BND BOB BOV BRL BSD BTN BWP BYN BZD CAD CDF CHE CHF CHW CLF CLP CNH CNY COP COU CRC CUP CVE CZK DJF DKK DOP DZD EGP ERN ETB EUR FJD FKP GBP GEL GHS GIP GMD GNF GTQ GYD HKD HNL HTG HUF IDR ILS INR IQD IRR ISK JMD JOD JPY KES KGS KHR KMF KPW KRW KWD KYD KZT LAK LBP LKR LRD LSL LYD MAD MDL MGA MKD MMK MNT MOP MRU MUR MVR MWK MXN MXV MYR MZN NAD NGN NIO NOK NPR NZD OMR PAB PEN PGK PHP PKR PLN PYG QAR RON RSD RUB RWF SAR SBD SCR SDG SEK SGD SHP SLE SOS SRD SSP STN SVC SYP SZL THB TJS TMT TND TOP TRY TTD TWD TZS UAH UGX USD USN UYI UYU UYW UZS VED VES VND VUV WST XAF XAG XAU XBA XBB XBC XBD XCD XCG XDR XOF XPD XPF XPT XSU XTS XUA XXX YER ZAR ZMW ZWG '"/>
    <let name="cl_eas" value="' 0002 0007 0009 0037 0060 0088 0096 0097 0106 0130 0135 0142 0151 0154 0158 0177 0183 0184 0188 0190 0191 0192 0193 0195 0196 0198 0199 0200 0201 0202 0204 0208 0209 0210 0211 0212 0213 0215 0216 0218 0221 0230 0235 0240 0242 0244 0245 0246 0248 9910 9913 9914 9915 9918 9919 9920 9922 9923 9924 9925 9926 9927 9928 9929 9930 9931 9932 9933 9934 9935 9936 9937 9938 9939 9940 9941 9942 9943 9944 9945 9946 9947 9948 9949 9950 9951 9952 9953 9957 9959 9960 '"/>
    <let name="cl_icd" value="' 0002 0003 0004 0005 0006 0007 0008 0009 0010 0011 0012 0013 0014 0015 0016 0017 0018 0019 0020 0021 0022 0023 0024 0025 0026 0027 0028 0029 0030 0031 0032 0033 0034 0035 0036 0037 0038 0039 0040 0041 0042 0043 0044 0045 0046 0047 0048 0049 0050 0051 0052 0053 0054 0055 0056 0057 0058 0059 0060 0061 0062 0063 0064 0065 0066 0067 0068 0069 0070 0071 0072 0073 0074 0075 0076 0077 0078 0079 0080 0081 0082 0083 0084 0085 0086 0087 0088 0089 0090 0091 0093 0094 0095 0096 0097 0098 0099 0100 0101 0102 0104 0105 0106 0107 0108 0109 0110 0111 0112 0113 0114 0115 0116 0117 0118 0119 0120 0121 0122 0123 0124 0125 0126 0127 0128 0129 0130 0131 0132 0133 0134 0135 0136 0137 0138 0139 0140 0141 0142 0143 0144 0145 0146 0147 0148 0149 0150 0151 0152 0153 0154 0155 0156 0157 0158 0159 0160 0161 0162 0163 0164 0165 0166 0167 0168 0169 0170 0171 0172 0173 0174 0175 0176 0177 0178 0179 0180 0183 0184 0185 0186 0187 0188 0189 0190 0191 0192 0193 0194 0195 0196 0197 0198 0199 0200 0201 0202 0203 0204 0205 0206 0207 0208 0209 0210 0211 0212 0213 0214 0215 0216 0217 0218 0219 0220 0221 0222 0223 0224 0225 0226 0227 0228 0229 0230 0231 0232 0233 0234 0235 0236 0237 0238 0239 0240 0241 0242 0243 0244 0245 0246 0247 0248 0249 0250 0251 '"/>
    
    <let name="cl_uncl1001_inv" value="' 71 80 82 84 102 218 219 331 380 382 383 386 388 389 393 395 480 553 575 623 780 817 870 875 876 877 '"/>
    <let name="cl_uncl1001_cn" value="' 81 83 261 381 396 532 '"/>

    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    <let name="srcDoc" value="(/pxs:TaxData/pxs:ReportedTransaction/pxs:SourceDocument/cec:ExtensionContent/inv:Invoice                             | /pxs:TaxData/pxs:ReportedTransaction/pxs:SourceDocument/cec:ExtensionContent/cn:CreditNote)[1]"/>
    <let name="txnType" value="normalize-space(($srcDoc/cbc:InvoiceTypeCode/@name | $srcDoc/cbc:CreditNoteTypeCode/@name)[1])"/>
    <let name="isValidBitString" value="matches($txnType, '^[01]{20}$')"/>
    <let name="txnSafe" value="if ($isValidBitString) then $txnType else 'XXXXXXXXXXXXXXXXXXXX'"/>
    <let name="isImportRCM" value="substring($txnSafe,9,1) = '1'"/>
    <let name="isProfitMarginSelf" value="substring($txnSafe,11,1) = '1'"/>
    <let name="isImportGoods" value="substring($txnSafe,13,1) = '1'"/>
    
    <let name="sellerTaxIdExempt" value="$isImportGoods or $isImportRCM or $isProfitMarginSelf"/>

    
    <rule context="/pxs:TaxData">
      <let name="dtc" value="normalize-space(pxs:DocumentTypeCode[1])"/>
      <let name="ds" value="normalize-space(pxs:DocumentScope[1])"/>
      <let name="rr" value="normalize-space(pxs:ReporterRole[1])"/>
      <let name="rtCount" value="count(pxs:ReportedTransaction)"/>

      
      <assert id="ibr-tdd-01" flag="fatal" test="normalize-space(cbc:CustomizationID[1]) = 'urn:peppol:taxdata:om-1'">[ibr-tdd-01] The Specification identifier (tdt-001) MUST use the value 'urn:peppol:taxdata:om-1'</assert>

      
      <assert id="ibr-tdd-02" flag="fatal" test="normalize-space(cbc:ProfileID[1]) = 'urn:peppol:taxreporting'">[ibr-tdd-02] The Business process type (tdt-002) MUST use the value 'urn:peppol:taxreporting'</assert>

      
      <assert id="ibr-tdd-03" flag="fatal" test="not(exists(cbc:ID))">[ibr-tdd-03] Only XML elements defined in this specification are allowed to be used</assert>


      <assert id="ibr-tdd-58" flag="fatal" test="exists(cbc:UUID)">[ibr-tdd-58] The Tax Data Document UUID (tdt-003) MUST be present.</assert>

      
      <assert id="ibr-tdd-89" flag="fatal" test="not(exists(cbc:UUID)) or matches(normalize-space(cbc:UUID[1]),'^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-4[0-9a-fA-F]{3}-[89abAB][0-9a-fA-F]{3}-[0-9a-fA-F]{12}$')">[ibr-tdd-89] The Tax Data Document UUID (tdt-003) MUST be a valid UUID version 4.</assert>

      
      <assert id="ibr-tdd-04" flag="fatal" test="string-length(normalize-space(cbc:IssueDate[1])) = 10">[ibr-tdd-04] The Tax Data Document issue date (tdt-004) MUST NOT contain timezone information</assert>

      
      <assert id="ibr-tdd-05" flag="fatal" test="matches(normalize-space(cbc:IssueTime[1]), '^(([01][0-9]|2[0-3]):[0-5][0-9]:[0-5][0-9]|24:00:00)(\.[0-9]+)?(Z|[+-][0-9]{2}:[0-9]{2})$')">[ibr-tdd-05] The Tax Data Document issue time (tdt-005) MUST be a valid time with time zone (hh:mm:ss followed by Z or a UTC offset such as +04:00)</assert>
      
      
      <assert id="ibr-tdd-06" flag="fatal" test="not(contains($dtc, ' ')) and contains($cl_dtc, concat(' ', $dtc, ' '))">[ibr-tdd-06] The Tax Data Document type code (tdt-006) (<value-of select="$dtc"/>) MUST be coded according to the code list</assert>
      
      
      <assert id="ibr-tdd-07" flag="fatal" test="not(contains($ds, ' ')) and contains($cl_ds, concat(' ', $ds, ' '))">[ibr-tdd-07] The Report scope (tdt-011) (<value-of select="$ds"/>) MUST be coded according to the code list</assert>
      
      
      <assert id="ibr-tdd-08" flag="fatal" test="not(contains($rr, ' ')) and contains($cl_rr, concat(' ', $rr, ' '))">[ibr-tdd-08] The Reporter's role (tdt-010) (<value-of select="$rr"/>) MUST be coded according to the code list</assert>
      
      
      <assert id="ibr-tdd-09" flag="fatal" test="$rtCount = 1">[ibr-tdd-09] Exactly one REPORTED TRANSACTION (tdg-01) MUST be present but found <value-of select="$rtCount"/> instead</assert>
    </rule>
    
    
    
    <rule context="/pxs:TaxData/pxs:ReportingParty">
      
      <assert id="ibr-tdd-10" flag="fatal" test="every $child in ('MarkCareIndicator', 'MarkAttentionIndicator', 'WebsiteURI', 'LogoReferenceID', 'IndustryClassificationCode',                                                                   'PartyIdentification', 'PartyName', 'Language', 'PostalAddress', 'PhysicalLocation', 'PartyTaxScheme',                                                                   'PartyLegalEntity', 'Contact', 'Person', 'AgentParty', 'ServiceProviderParty', 'PowerOfAttorney', 'FinancialAccount')                                                     satisfies count (*[local-name(.) = $child]) = 0">[ibr-tdd-10] Only XML elements defined in this specification are allowed to be used</assert>
      
      
      <assert id="ibr-tdd-11" flag="fatal" test="exists(cbc:EndpointID)">[ibr-tdd-11] Reporter's electronic address (tdt-007) MUST be present</assert>
      
      
      <assert id="ibr-tdd-12" flag="fatal" test="exists(cbc:EndpointID/@schemeID)">[ibr-tdd-12] Reporter's electronic address Scheme identifier (tdt-007-1) MUST be present</assert>
      
      
      <assert id="ibr-tdd-13" flag="fatal" test="every $s in cbc:EndpointID/@schemeID satisfies                                                    (not(contains(normalize-space($s), ' ')) and contains($cl_eas, concat(' ', normalize-space($s), ' ')))">[ibr-tdd-13] Reporter's electronic address Scheme identifier (tdt-007-1) (<value-of select="cbc:EndpointID/@schemeID"/>) MUST be coded according to the EAS code list</assert>

      
      <assert id="ibr-tdd-99" flag="fatal" test="every $e in cbc:EndpointID[normalize-space(@schemeID) = '0248'] satisfies                                                    (matches(normalize-space($e), '^OM[0-9]{9}[0-9X]$') or matches(normalize-space($e), '^99777[0-9]{7}$'))">[ibr-tdd-99] Reporter's electronic address (tdt-007) with the scheme identifier '0248' MUST be 'OM' followed by exactly 10 characters, where the first 9 are digits and the last is a digit or 'X', or an OTA substitute identifier: '99777' followed by 7 digits</assert>
    </rule>

    
    
    <rule context="/pxs:TaxData/pxs:ReceivingParty">
      
      <assert id="ibr-tdd-14" flag="fatal" test="every $child in ('MarkCareIndicator', 'MarkAttentionIndicator', 'WebsiteURI', 'LogoReferenceID', 'IndustryClassificationCode',                                                                   'PartyIdentification', 'PartyName', 'Language', 'PostalAddress', 'PhysicalLocation', 'PartyTaxScheme',                                                                   'PartyLegalEntity', 'Contact', 'Person', 'AgentParty', 'ServiceProviderParty', 'PowerOfAttorney', 'FinancialAccount')                                                     satisfies count (*[local-name(.) = $child]) = 0">[ibr-tdd-14] Only XML elements defined in this specification are allowed to be used</assert>
      
      
      <assert id="ibr-tdd-15" flag="fatal" test="exists(cbc:EndpointID)">[ibr-tdd-15] Receiver's electronic address (tdt-008) MUST be present</assert>
      
      
      <assert id="ibr-tdd-16" flag="fatal" test="exists(cbc:EndpointID/@schemeID)">[ibr-tdd-16] Receiver's electronic address Scheme identifier (tdt-008-1) MUST be present</assert>
      
      
      <assert id="ibr-tdd-17" flag="fatal" test="every $s in cbc:EndpointID/@schemeID satisfies normalize-space($s) = '0242'">[ibr-tdd-17] Receiver's electronic address Scheme identifier (tdt-008-1) MUST refer to an SPID ('0242')</assert>
    </rule>
    
    
    
    <rule context="/pxs:TaxData/pxs:ReportersRepresentative">
      <let name="pidCount" value="count(cac:PartyIdentification)"/>

      
      <assert id="ibr-tdd-18" flag="fatal" test="every $child in ('MarkCareIndicator', 'MarkAttentionIndicator', 'WebsiteURI', 'EndpointID', 'LogoReferenceID',                                                                    'IndustryClassificationCode', 'PartyName', 'Language', 'PostalAddress', 'PhysicalLocation', 'PartyTaxScheme',                                                                   'PartyLegalEntity', 'Contact', 'Person', 'AgentParty', 'ServiceProviderParty', 'PowerOfAttorney', 'FinancialAccount')                                                     satisfies count (*[local-name(.) = $child]) = 0">[ibr-tdd-18] Only XML elements defined in this specification are allowed to be used</assert>
      
      
      <assert id="ibr-tdd-19" flag="fatal" test="$pidCount = 1">[ibr-tdd-19] Exactly one Reporter's Representative ID (tdt-009) MUST be present but found <value-of select="$pidCount"/> instead</assert>
    </rule>
    
    <rule context="/pxs:TaxData/pxs:ReportersRepresentative/cac:PartyIdentification">
      

      
      <assert id="ibr-tdd-20" flag="fatal" test="exists(cbc:ID/@schemeID)">[ibr-tdd-20] Reporter's Representative ID Scheme identifier (tdt-009-1) MUST be present</assert>
      
      
      <assert id="ibr-tdd-21" flag="fatal" test="every $s in cbc:ID/@schemeID satisfies normalize-space($s) = '0242'">[ibr-tdd-21] Reporter's Representative ID Scheme identifier (tdt-009-1) MUST refer to an SPID ('0242')</assert>
    </rule>
    
    <rule context="/pxs:TaxData/pxs:ReportedTransaction">

      
      <assert id="ibr-tdd-59" flag="fatal" test="exists(cbc:IssueDate) and string-length(normalize-space(cbc:IssueDate[1])) = 10">[ibr-tdd-59] The Invoice receipt date (tdom-04), the date when the invoice or invoice data was received by C2 from C1 (Reporter's role 01) or by C3 from C2 (Reporter's role 02), MUST be present and MUST NOT contain time zone information</assert>

      
      <assert id="ibr-tdd-60" flag="fatal" test="matches(normalize-space(cbc:IssueTime[1]), '^(([01][0-9]|2[0-3]):[0-5][0-9]:[0-5][0-9]|24:00:00)(\.[0-9]+)?(Z|[+-][0-9]{2}:[0-9]{2})$')">[ibr-tdd-60] The Invoice receipt time (tdom-05), the time when the invoice or invoice data was received by C2 from C1 (Reporter's role 01) or by C3 from C2 (Reporter's role 02), MUST be present and MUST be a valid time with time zone (hh:mm:ss followed by Z or a UTC offset such as +04:00)</assert>

      <assert id="ibr-tdd-22" flag="fatal" test="exists(pxs:ReportedDocument)">[ibr-tdd-22] The REPORTED DOCUMENT (tdg-02) MUST be present</assert>

      
      <assert id="ibr-tdd-90" flag="fatal" test="count(pxs:CustomContent[normalize-space((cbc:ID)[1]) = 'btom-020']) &lt;= 1">[ibr-tdd-90] The Total amount due (profit margin) (btom-020) MUST NOT be reported more than once</assert>

      
      <assert id="ibr-tdd-23" flag="fatal" test="exists(pxs:SourceDocument)">[ibr-tdd-23] The SOURCE DOCUMENT (tdg-03) MUST be present</assert>
    </rule>
    
    <rule context="/pxs:TaxData/pxs:ReportedTransaction/pxs:ReportedDocument">
      <let name="currentPath" value="pxc:genPath(.)"/>
      <let name="has_dcc" value="exists(cbc:DocumentCurrencyCode)"/>
      <let name="dcc" value="normalize-space(cbc:DocumentCurrencyCode[1])"/>
      <let name="has_tcc" value="exists(cbc:TaxCurrencyCode)"/>
      <let name="tcc" value="normalize-space(cbc:TaxCurrencyCode[1])"/>
      <let name="dtc" value="normalize-space(pxs:DocumentTypeCode[1])"/>
      <let name="currencyCount" value="if ($has_tcc) then (2) else (1)"/>
      <let name="ttCount" value="count(cac:TaxTotal)"/>
      <let name="mtCount" value="count(pxs:MonetaryTotal)"/>
    
      
      <assert id="ibr-tdd-24" flag="fatal" test="exists(cbc:CustomizationID)">[ibr-tdd-24] The Specification identifier (ibt-024) MUST be present</assert>
      
      
      <assert id="ibr-tdd-25" flag="fatal" test="exists(cbc:ProfileID)">[ibr-tdd-25] The Business process type (ibt-023) MUST be present</assert>
      
      
      <assert id="ibr-tdd-26" flag="fatal" test="exists(cbc:ID)">[ibr-tdd-26] The Invoice number (ibt-001) MUST be present</assert>
      
      
      <assert id="ibr-tdd-27" flag="fatal" test="matches(normalize-space(cbc:UUID[1]),'^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-5[0-9a-fA-F]{3}-[89abAB][0-9a-fA-F]{3}-[0-9a-fA-F]{12}$')">[ibr-tdd-27] The Unique Identifier Number (btom-002) MUST be present and MUST be a valid UUID version 5.</assert>
      
      
      <assert id="ibr-tdd-28" flag="fatal" test="exists(cbc:IssueDate)">[ibr-tdd-28] The Invoice issue date (ibt-002) MUST be present</assert>
      
      
      
      
      <assert id="ibr-tdd-29" flag="fatal" test="exists(pxs:DocumentTypeCode)">[ibr-tdd-29] The Invoice type code (ibt-003) MUST be present</assert>

      
      <assert id="ibr-tdd-91" flag="fatal" test="not(exists(pxs:DocumentTypeCode)) or                                                  ($dtc != '' and not(contains($dtc, ' ')) and contains(concat($cl_uncl1001_inv, $cl_uncl1001_cn), concat(' ', $dtc, ' ')))">[ibr-tdd-91] The Invoice type code (ibt-003) (<value-of select="$dtc"/>) MUST be coded according to the UNTDID 1001 code list</assert>
      
      
      <assert id="ibr-tdd-30" flag="fatal" test="exists(cbc:DocumentCurrencyCode)">[ibr-tdd-30] The Document currency code (ibt-005) MUST be present</assert>
      
      <assert id="ibr-tdd-30-1" flag="fatal" test="not($has_dcc) or (not(contains($dcc, ' ')) and contains($cl_currency, concat(' ', $dcc, ' ')))">[ibr-tdd-30-1] The Document currency code (ibt-005) (<value-of select="$dcc"/>) MUST be coded according to the code list</assert>
      
      

      
      <assert id="ibr-tdd-31" flag="fatal" test="not($has_tcc) or $dcc != $tcc">[ibr-tdd-31] The Accounting currency code (ibt-006) (<value-of select="$tcc"/>) MUST be different from Document currency code (ibt-005) (<value-of select="$dcc"/>)</assert>

      <assert id="ibr-tdd-31-1" flag="fatal" test="not($has_tcc) or (not(contains($tcc, ' ')) and contains($cl_currency, concat(' ', $tcc, ' ')))">[ibr-tdd-31-1] The Accounting currency code (ibt-006) (<value-of select="$tcc"/>) MUST be coded according to the code list</assert>
      
      
      <assert id="ibr-tdd-32" flag="fatal" test="exists(cac:AccountingSupplierParty)">[ibr-tdd-32] The SELLER (ibg-04) MUST be present</assert>

      
      
      <assert id="ibr-tdd-33" flag="fatal" test="exists(cac:AccountingCustomerParty)">[ibr-tdd-33] The BUYER (ibg-07) MUST be present</assert>

      
      
      <assert id="ibr-tdd-34" flag="fatal" test="$ttCount = $currencyCount">[ibr-tdd-34] One Invoice total VAT amount (ibt-110) and, when the Accounting currency code (ibt-006) is given, one Invoice total VAT amount in tax accounting currency (ibt-111) MUST be provided</assert>

      
      <assert id="ibr-tdd-35" flag="fatal" test="count(cac:TaxTotal[cbc:TaxAmount/@currencyID = $dcc]) = 1">[ibr-tdd-35] Exactly 1 Invoice total VAT amount (ibt-110) MUST be provided for Document currency code (ibt-005) (<value-of select="$dcc"/>)</assert>

      
      <assert id="ibr-tdd-36" flag="fatal" test="not($has_tcc) or count(cac:TaxTotal[cbc:TaxAmount/@currencyID = $tcc]) = 1">[ibr-tdd-36] Exactly 1 Invoice total VAT amount in tax accounting currency (ibt-111) MUST be provided for Accounting currency code (ibt-006) (<value-of select="$tcc"/>)</assert>

      
      
      <assert id="ibr-tdd-37" flag="fatal" test="$mtCount = 1">[ibr-tdd-37] Exactly 1 <value-of select="$currentPath"/>/pxs:MonetaryTotal element MUST be present but found <value-of select="$mtCount"/> elements</assert>

      
      <assert id="ibr-tdd-38" flag="fatal" test="$mtCount != 1 or count(pxs:MonetaryTotal[cbc:TaxExclusiveAmount/@currencyID = $dcc]) = 1">[ibr-tdd-38] Exactly 1 <value-of select="$currentPath"/>/pxs:MonetaryTotal element with an amount using Document Currency <value-of select="$dcc"/>  MUST be present</assert>
    </rule>

    <rule context="/pxs:TaxData/pxs:ReportedTransaction/pxs:ReportedDocument/cac:AccountingSupplierParty">
      <let name="currentPath" value="pxc:genPath(.)"/>

      
      <assert id="ibr-tdd-39" flag="fatal" test="every $child in ('CustomerAssignedAccountID', 'DataSendingCapability',                                                                    'DespatchContact', 'AccountingContact', 'SellerContact')                                                     satisfies count (*[local-name(.) = $child]) = 0">[ibr-tdd-39] Only XML elements defined in this specification are allowed to be used</assert>

      
      <assert id="ibr-tdd-40" flag="fatal" test="exists(cac:Party)">[ibr-tdd-40] The <value-of select="$currentPath"/>/cac:Party element MUST be present</assert>

      
      <assert id="ibr-tdd-96" flag="fatal" test="count(cbc:AdditionalAccountID) &lt;= 1">[ibr-tdd-96] The Seller UUID (btom-004) MUST NOT be present more than once</assert>
    </rule>

    <rule context="/pxs:TaxData/pxs:ReportedTransaction/pxs:ReportedDocument/cac:AccountingSupplierParty/cac:Party">
      <let name="currentPath" value="pxc:genPath(.)"/>
      <let name="vatPts" value="cac:PartyTaxScheme[cac:TaxScheme/cbc:ID[normalize-space(.) = 'VAT']]"/>
      <let name="otherPts" value="cac:PartyTaxScheme[not(cac:TaxScheme/cbc:ID[normalize-space(.) = 'VAT'])]"/>

      
      <assert id="ibr-tdd-41" flag="fatal" test="every $child in ('MarkCareIndicator', 'MarkAttentionIndicator', 'WebsiteURI', 'LogoReferenceID', 'EndpointID',                                                                   'IndustryClassificationCode', 'PartyIdentification', 'PartyName', 'Language', 'PostalAddress', 'PhysicalLocation', 'Contact', 'Person', 'AgentParty', 'ServiceProviderParty', 'PowerOfAttorney', 'FinancialAccount')                                                    satisfies count (*[local-name(.) = $child]) = 0">[ibr-tdd-41] Only XML elements defined in this specification are allowed to be used</assert>

      
      <assert id="ibr-tdd-42" flag="fatal" test="($sellerTaxIdExempt or exists($vatPts/cbc:CompanyID)) and count($vatPts) &lt;= 1 and count($otherPts) &lt;= 1">[ibr-tdd-42] The Seller VAT identifier (ibt-031) MUST be present except when the Invoice transaction type (btom-001) is an invoice for import of goods, import of service RCM or profit margin self invoice. The Seller VAT identifier (ibt-031) and the Seller tax registration identifier (ibt-032) MUST NOT be present more than once</assert>

      
      <assert id="ibr-tdd-65" flag="fatal" test="count(cac:PartyLegalEntity) = 1">[ibr-tdd-65] The <value-of select="$currentPath"/>/cac:PartyLegalEntity element MUST be present exactly once</assert>
    </rule>

    <rule context="/pxs:TaxData/pxs:ReportedTransaction/pxs:ReportedDocument/cac:AccountingSupplierParty/cac:Party/cac:PartyTaxScheme">
      <let name="isVATIN" value="exists(cac:TaxScheme/cbc:ID[normalize-space(.) = 'VAT'])"/>
      <let name="btID" value="if ($isVATIN) then ('ibt-031') else ('ibt-032')"/>
      <let name="btName" value="if ($isVATIN) then ('Seller VAT identifier') else ('Seller tax registration identifier')"/>
    
      
      <assert id="ibr-tdd-43" flag="fatal" test="every $child in ('RegistrationName', 'TaxLevelCode', 'ExemptionReasonCode', 'ExemptionReason', 'RegistrationAddress')                                                    satisfies count (*[local-name(.) = $child]) = 0">[ibr-tdd-43] Only XML elements defined in this specification are allowed to be used</assert>

      
      <assert id="ibr-tdd-44" flag="fatal" test="exists(cbc:CompanyID)">[ibr-tdd-44] The <value-of select="$btName"/> (<value-of select="$btID"/>) MUST be present</assert>

      
      
      
      <assert id="ibr-tdd-45" flag="fatal" test="exists(cac:TaxScheme/cbc:ID)">[ibr-tdd-45] The Tax scheme code (ibt-031-1) of the Seller VAT identifier (ibt-031), or the tax scheme code of the Seller tax registration identifier (ibt-032), MUST be present</assert>
    </rule>
    <rule context="/pxs:TaxData/pxs:ReportedTransaction/pxs:ReportedDocument/cac:AccountingSupplierParty/cac:Party/cac:PartyLegalEntity">
      <assert id="ibr-tdd-61" flag="fatal" test="every $child in ('CompanyID', 'RegistrationDate', 'RegistrationExpirationDate', 'CompanyLegalFormCode', 'CompanyLegalForm', 'SoleProprietorshipIndicator', 'CompanyLiquidationStatusCode', 'CorporateStockAmount',  'FullyPaidSharesIndicator', 'RegistrationAddress', 'CorporateRegistrationScheme', 'HeadOfficeParty', 'ShareholderParty')                                                     satisfies count (*[local-name(.) = $child]) = 0">[ibr-tdd-61] Only XML elements defined in this specification are allowed to be used</assert>
        
        
        <assert id="ibr-tdd-62" flag="fatal" test="normalize-space(cbc:RegistrationName[1]) != ''">[ibr-tdd-62] The Seller name (ibt-027) MUST be present and MUST NOT be empty</assert>
    </rule>

    <rule context="/pxs:TaxData/pxs:ReportedTransaction/pxs:ReportedDocument/cac:AccountingCustomerParty">
      <let name="currentPath" value="pxc:genPath(.)"/>

      
      <assert id="ibr-tdd-46" flag="fatal" test="every $child in ('CustomerAssignedAccountID', 'SupplierAssignedAccountID', 'AdditionalAccountID',                                                                    'DeliveryContact', 'AccountingContact', 'BuyerContact')                                                     satisfies count (*[local-name(.) = $child]) = 0">[ibr-tdd-46] Only XML elements defined in this specification are allowed to be used</assert>

      
      <assert id="ibr-tdd-47" flag="fatal" test="exists(cac:Party)">[ibr-tdd-47] The <value-of select="$currentPath"/>/cac:Party element MUST be present</assert>
    </rule>

    <rule context="/pxs:TaxData/pxs:ReportedTransaction/pxs:ReportedDocument/cac:AccountingCustomerParty/cac:Party">
      <let name="currentPath" value="pxc:genPath(.)"/>

      
      <assert id="ibr-tdd-48" flag="fatal" test="every $child in ('MarkCareIndicator', 'MarkAttentionIndicator', 'WebsiteURI', 'LogoReferenceID', 'EndpointID',                                                                   'IndustryClassificationCode', 'PartyName', 'Language', 'PostalAddress', 'PhysicalLocation', 'Contact', 'Person', 'AgentParty', 'ServiceProviderParty', 'PowerOfAttorney', 'FinancialAccount')                                                    satisfies count (*[local-name(.) = $child]) = 0">[ibr-tdd-48] Only XML elements defined in this specification are allowed to be used</assert>

      
      <assert id="ibr-tdd-94" flag="fatal" test="count(cac:PartyIdentification) &lt;= 1">[ibr-tdd-94] The Buyer identifier (ibt-046) MUST NOT be present more than once</assert>

      <assert id="ibr-tdd-95" flag="fatal" test="count(cac:PartyTaxScheme) &lt;= 1">[ibr-tdd-95] The Buyer VAT identifier (ibt-048) MUST NOT be present more than once</assert>

      
      <assert id="ibr-tdd-66" flag="fatal" test="count(cac:PartyLegalEntity) = 1">[ibr-tdd-66] The <value-of select="$currentPath"/>/cac:PartyLegalEntity element MUST be present exactly once</assert>
    </rule>

    <rule context="/pxs:TaxData/pxs:ReportedTransaction/pxs:ReportedDocument/cac:AccountingCustomerParty/cac:Party/cac:PartyIdentification">
      
      
      <assert id="ibr-tdd-92" flag="fatal" test="every $s in cbc:ID/@schemeID satisfies                                                    (not(contains(normalize-space($s), ' ')) and contains($cl_icd, concat(' ', normalize-space($s), ' ')))">[ibr-tdd-92] The Buyer identifier Scheme identifier (ibt-046-1) (<value-of select="cbc:ID/@schemeID"/>) MUST be coded according to the ISO 6523 ICD code list</assert>
    </rule>

    <rule context="/pxs:TaxData/pxs:ReportedTransaction/pxs:ReportedDocument/cac:AccountingCustomerParty/cac:Party/cac:PartyTaxScheme">
      
      <assert id="ibr-tdd-49" flag="fatal" test="every $child in ('RegistrationName', 'TaxLevelCode', 'ExemptionReasonCode', 'ExemptionReason', 'RegistrationAddress')                                                    satisfies count (*[local-name(.) = $child]) = 0">[ibr-tdd-49] Only XML elements defined in this specification are allowed to be used</assert>

      
      <assert id="ibr-tdd-50" flag="fatal" test="exists(cbc:CompanyID)">[ibr-tdd-50] The Buyer VAT identifier (ibt-048) MUST be present</assert>

      
      
      <assert id="ibr-tdd-97" flag="fatal" test="exists(cac:TaxScheme/cbc:ID)">[ibr-tdd-97] The Buyer Tax scheme code (ibt-048-1) MUST be present</assert>
    </rule>

    <rule context="/pxs:TaxData/pxs:ReportedTransaction/pxs:ReportedDocument/cac:AccountingCustomerParty/cac:Party/cac:PartyLegalEntity">
      <assert id="ibr-tdd-63" flag="fatal" test="every $child in ('CompanyID', 'RegistrationDate', 'RegistrationExpirationDate', 'CompanyLegalFormCode', 'CompanyLegalForm', 'SoleProprietorshipIndicator', 'CompanyLiquidationStatusCode', 'CorporateStockAmount',  'FullyPaidSharesIndicator', 'RegistrationAddress', 'CorporateRegistrationScheme', 'HeadOfficeParty', 'ShareholderParty')                                                     satisfies count (*[local-name(.) = $child]) = 0">[ibr-tdd-63] Only XML elements defined in this specification are allowed to be used</assert>
        
        
        <assert id="ibr-tdd-64" flag="fatal" test="normalize-space(cbc:RegistrationName[1]) != ''">[ibr-tdd-64] The Buyer name (ibt-044) MUST be present and MUST NOT be empty</assert>
    </rule>

    <rule context="/pxs:TaxData/pxs:ReportedTransaction/pxs:ReportedDocument/cac:TaxTotal">
      
      <assert id="ibr-tdd-51" flag="fatal" test="every $child in ('RoundingAmount', 'TaxEvidenceIndicator', 'TaxIncludedIndicator', 'TaxSubtotal')                                                     satisfies count (*[local-name(.) = $child]) = 0">[ibr-tdd-51] Only XML elements defined in this specification are allowed to be used</assert>
      
      
    </rule>

    
    <rule context="/pxs:TaxData/pxs:ReportedTransaction/pxs:ReportedDocument/pxs:MonetaryTotal">
      <let name="dc" value="normalize-space(../cbc:DocumentCurrencyCode[1])"/>

      
      <assert id="ibr-tdd-52" flag="fatal" test="exists(cbc:TaxExclusiveAmount)">[ibr-tdd-52] The Invoice total amount without VAT (ibt-109) MUST be present</assert>

      
      <assert id="ibr-tdd-53" flag="fatal" test="cbc:TaxExclusiveAmount/@currencyID = $dc">[ibr-tdd-53] The Invoice total amount without VAT (ibt-109) currency MUST match the Document currency code (ibt-005) (<value-of select="$dc"/>)</assert>
      
      
      <assert id="ibr-tdd-54" flag="fatal" test="not(exists(cbc:TaxInclusiveAmount))">[ibr-tdd-54] Only XML elements defined in this specification are allowed to be used</assert>
    </rule>
    
    <rule context="/pxs:TaxData/pxs:ReportedTransaction/pxs:CustomContent">
      <let name="currentPath" value="pxc:genPath(.)"/>
      
      
      
      
      
      <assert id="ibr-tdd-55" flag="fatal" test="exists(cbc:Value)">[ibr-tdd-55] The <value-of select="$currentPath"/> MUST use the simple cbc:Value element</assert>

      
      <assert id="ibr-tdd-98" flag="fatal" test="not(normalize-space((cbc:ID)[1]) = 'btom-020')                                                  or (every $v in cbc:Value satisfies                                                      (normalize-space($v) castable as xs:decimal                                                       and (not(contains(normalize-space($v), '.'))                                                            or string-length(substring-after(normalize-space($v), '.')) le 3)))">[ibr-tdd-98] The Total amount due (profit margin) (btom-020) (<value-of select="cbc:Value"/>) MUST be a number with a maximum of 3 decimals, using a period as decimal separator</assert>
    </rule>
    
    <rule context="/pxs:TaxData/pxs:ReportedTransaction/pxs:SourceDocument">
      <let name="currentPath" value="pxc:genPath(.)"/>

      
      <assert id="ibr-tdd-56" flag="fatal" test="every $child in ('ID', 'Name', 'ExtensionAgencyID', 'ExtensionAgencyName', 'ExtensionVersionID', 'ExtensionAgencyURI',                                                                   'ExtensionURI', 'ExtensionReasonCode', 'ExtensionReason')                                                     satisfies count (*[local-name(.) = $child]) = 0">[ibr-tdd-56] Only XML elements defined in this specification are allowed to be used</assert>
      
      
    </rule>
    
    <rule context="/pxs:TaxData/pxs:ReportedTransaction/pxs:SourceDocument/cec:ExtensionContent">
      
      <assert id="ibr-tdd-57" flag="fatal" test="exists(inv:Invoice) or exists(cn:CreditNote)">[ibr-tdd-57] The Invoice XML (tdt-012) MUST contain either a UBL 2.1 Invoice or a UBL 2.1 Credit Note</assert>
    </rule>
  </pattern>

  
  
  
  
  
  
  
  
  
  
  <pattern id="source-consistency">
    <rule context="/pxs:TaxData/pxs:ReportedTransaction/pxs:ReportedDocument">
      <let name="src" value="(../pxs:SourceDocument/cec:ExtensionContent/inv:Invoice | ../pxs:SourceDocument/cec:ExtensionContent/cn:CreditNote)[1]"/>
      <let name="srcDcc" value="normalize-space(($src/cbc:DocumentCurrencyCode)[1])"/>
      <let name="srcTcc" value="normalize-space(($src/cbc:TaxCurrencyCode)[1])"/>
      <let name="dcc" value="normalize-space(cbc:DocumentCurrencyCode[1])"/>
      <let name="tcc" value="normalize-space(cbc:TaxCurrencyCode[1])"/>
      <let name="srcSeller" value="$src/cac:AccountingSupplierParty"/>
      <let name="srcBuyer" value="$src/cac:AccountingCustomerParty/cac:Party"/>
      <let name="tddSeller" value="cac:AccountingSupplierParty"/>
      <let name="tddBuyer" value="cac:AccountingCustomerParty/cac:Party"/>
      <let name="tddSellerVat" value="$tddSeller/cac:Party/cac:PartyTaxScheme[cac:TaxScheme/cbc:ID[normalize-space(.) = 'VAT']]"/>
      <let name="srcSellerVat" value="$srcSeller/cac:Party/cac:PartyTaxScheme[cac:TaxScheme/cbc:ID[normalize-space(.) = 'VAT']]"/>
      <let name="srcBuyerVat" value="$srcBuyer/cac:PartyTaxScheme[cac:TaxScheme/cbc:ID[normalize-space(.) = 'VAT']]"/>
      <let name="tddSellerTax" value="$tddSeller/cac:Party/cac:PartyTaxScheme[not(cac:TaxScheme/cbc:ID[normalize-space(.) = 'VAT'])]"/>
      <let name="srcSellerTax" value="$srcSeller/cac:Party/cac:PartyTaxScheme[not(cac:TaxScheme/cbc:ID[normalize-space(.) = 'VAT'])]"/>
      <let name="pmTotal" value="../pxs:CustomContent[cbc:ID[normalize-space(.) = 'btom-020']]/cbc:Value"/>
      <let name="srcPmTotal" value="$src/cac:AdditionalDocumentReference[cbc:DocumentTypeCode[normalize-space(.) = 'PM_TOTAL']]/cbc:DocumentDescription"/>

      <assert id="ibr-tdd-67" flag="fatal" test="pxc:sameValue(cbc:ID, $src/cbc:ID)">[ibr-tdd-67] The Invoice number (ibt-001) (<value-of select="cbc:ID"/>) MUST match the source document (<value-of select="$src/cbc:ID"/>)</assert>

      <assert id="ibr-tdd-68" flag="fatal" test="pxc:sameValue(cbc:UUID/lower-case(normalize-space(.)), $src/cbc:UUID/lower-case(normalize-space(.)))">[ibr-tdd-68] The Unique Identifier Number (btom-002) (<value-of select="cbc:UUID"/>) MUST match the source document (<value-of select="$src/cbc:UUID"/>)</assert>

      <assert id="ibr-tdd-69" flag="fatal" test="pxc:sameValue(cbc:IssueDate, $src/cbc:IssueDate)">[ibr-tdd-69] The Invoice issue date (ibt-002) (<value-of select="cbc:IssueDate"/>) MUST match the source document (<value-of select="$src/cbc:IssueDate"/>)</assert>

      <assert id="ibr-tdd-70" flag="fatal" test="pxc:sameTime(cbc:IssueTime, $src/cbc:IssueTime)">[ibr-tdd-70] The Invoice issue time (ibt-168) (<value-of select="cbc:IssueTime"/>) MUST match the source document (<value-of select="$src/cbc:IssueTime"/>)</assert>

      <assert id="ibr-tdd-71" flag="fatal" test="pxc:sameValue(pxs:DocumentTypeCode, $src/cbc:InvoiceTypeCode | $src/cbc:CreditNoteTypeCode)">[ibr-tdd-71] The Invoice type code (ibt-003) (<value-of select="pxs:DocumentTypeCode"/>) MUST match the source document (<value-of select="$src/cbc:InvoiceTypeCode | $src/cbc:CreditNoteTypeCode"/>)</assert>

      <assert id="ibr-tdd-72" flag="fatal" test="pxc:sameValue(cbc:ProfileID, $src/cbc:ProfileID)">[ibr-tdd-72] The Business process type (ibt-023) (<value-of select="cbc:ProfileID"/>) MUST match the source document (<value-of select="$src/cbc:ProfileID"/>)</assert>

      <assert id="ibr-tdd-73" flag="fatal" test="pxc:sameValue(cbc:CustomizationID, $src/cbc:CustomizationID)">[ibr-tdd-73] The Specification identifier (ibt-024) (<value-of select="cbc:CustomizationID"/>) MUST match the source document (<value-of select="$src/cbc:CustomizationID"/>)</assert>

      <assert id="ibr-tdd-74" flag="fatal" test="pxc:sameValue(cbc:DocumentCurrencyCode, $src/cbc:DocumentCurrencyCode)">[ibr-tdd-74] The Document currency code (ibt-005) (<value-of select="cbc:DocumentCurrencyCode"/>) MUST match the source document (<value-of select="$src/cbc:DocumentCurrencyCode"/>)</assert>

      <assert id="ibr-tdd-75" flag="fatal" test="pxc:sameValue(cbc:TaxCurrencyCode, $src/cbc:TaxCurrencyCode)">[ibr-tdd-75] The Accounting currency code (ibt-006) (<value-of select="cbc:TaxCurrencyCode"/>) MUST match the source document (<value-of select="$src/cbc:TaxCurrencyCode"/>)</assert>

      <assert id="ibr-tdd-76" flag="fatal" test="pxc:sameAmount(pxs:MonetaryTotal/cbc:TaxExclusiveAmount, $src/cac:LegalMonetaryTotal/cbc:TaxExclusiveAmount)">[ibr-tdd-76] The Invoice total amount without VAT (ibt-109) (<value-of select="pxs:MonetaryTotal/cbc:TaxExclusiveAmount"/>) MUST match the source document (<value-of select="$src/cac:LegalMonetaryTotal/cbc:TaxExclusiveAmount"/>)</assert>

      <assert id="ibr-tdd-77" flag="fatal" test="pxc:sameAmount(cac:TaxTotal/cbc:TaxAmount[@currencyID = $dcc], $src/cac:TaxTotal/cbc:TaxAmount[@currencyID = $srcDcc])">[ibr-tdd-77] The Invoice total VAT amount (ibt-110) (<value-of select="cac:TaxTotal/cbc:TaxAmount[@currencyID = $dcc]"/>) MUST match the source document (<value-of select="$src/cac:TaxTotal/cbc:TaxAmount[@currencyID = $srcDcc]"/>)</assert>

      <assert id="ibr-tdd-78" flag="fatal" test="pxc:sameAmount(cac:TaxTotal/cbc:TaxAmount[@currencyID = $tcc and $tcc != ''], $src/cac:TaxTotal/cbc:TaxAmount[@currencyID = $srcTcc])">[ibr-tdd-78] The Invoice total VAT amount in tax accounting currency (ibt-111) (<value-of select="cac:TaxTotal/cbc:TaxAmount[@currencyID = $tcc and $tcc != '']"/>) MUST match the source document (<value-of select="$src/cac:TaxTotal/cbc:TaxAmount[@currencyID = $srcTcc]"/>)</assert>

      <assert id="ibr-tdd-79" flag="fatal" test="pxc:sameAmount($pmTotal, $srcPmTotal)">[ibr-tdd-79] The Total amount due (profit margin) (btom-020) (<value-of select="$pmTotal"/>) MUST match the source document (<value-of select="$srcPmTotal"/>)</assert>

      <assert id="ibr-tdd-80" flag="fatal" test="pxc:sameValue($tddSeller/cbc:AdditionalAccountID/lower-case(normalize-space(.)), $srcSeller/cbc:AdditionalAccountID/lower-case(normalize-space(.)))">[ibr-tdd-80] The Seller UUID (btom-004) (<value-of select="$tddSeller/cbc:AdditionalAccountID"/>) MUST match the source document (<value-of select="$srcSeller/cbc:AdditionalAccountID"/>)</assert>

      <assert id="ibr-tdd-81" flag="fatal" test="pxc:sameValue($tddSellerVat/cbc:CompanyID, $srcSellerVat/cbc:CompanyID)">[ibr-tdd-81] The Seller VAT identifier (ibt-031) (<value-of select="$tddSellerVat/cbc:CompanyID"/>) MUST match the source document (<value-of select="$srcSellerVat/cbc:CompanyID"/>)</assert>

      <assert id="ibr-tdd-82" flag="fatal" test="every $pts in $tddSeller/cac:Party/cac:PartyTaxScheme satisfies                                                    (empty($srcSeller/cac:Party/cac:PartyTaxScheme[normalize-space(cbc:CompanyID[1]) = normalize-space($pts/cbc:CompanyID[1])])                                                     or (some $srcPts in $srcSeller/cac:Party/cac:PartyTaxScheme[normalize-space(cbc:CompanyID[1]) = normalize-space($pts/cbc:CompanyID[1])]                                                         satisfies pxc:sameValue($pts/cac:TaxScheme/cbc:ID, $srcPts/cac:TaxScheme/cbc:ID)))">[ibr-tdd-82] The Tax scheme code (ibt-031-1) of the Seller VAT identifier (ibt-031) and the tax scheme code of the Seller tax registration identifier (ibt-032) (<value-of select="string-join($tddSeller/cac:Party/cac:PartyTaxScheme/cac:TaxScheme/cbc:ID, ', ')"/>) MUST match the tax scheme code of the same identifier in the source document (<value-of select="string-join($srcSeller/cac:Party/cac:PartyTaxScheme/cac:TaxScheme/cbc:ID, ', ')"/>)</assert>

      <assert id="ibr-tdd-93" flag="fatal" test="pxc:sameValue($tddSellerTax/cbc:CompanyID, $srcSellerTax/cbc:CompanyID)">[ibr-tdd-93] The Seller tax registration identifier (ibt-032) (<value-of select="$tddSellerTax/cbc:CompanyID"/>) MUST match the source document (<value-of select="$srcSellerTax/cbc:CompanyID"/>)</assert>

      <assert id="ibr-tdd-83" flag="fatal" test="pxc:sameValue($tddSeller/cac:Party/cac:PartyLegalEntity/cbc:RegistrationName, $srcSeller/cac:Party/cac:PartyLegalEntity/cbc:RegistrationName)">[ibr-tdd-83] The Seller name (ibt-027) (<value-of select="$tddSeller/cac:Party/cac:PartyLegalEntity/cbc:RegistrationName"/>) MUST match the source document (<value-of select="$srcSeller/cac:Party/cac:PartyLegalEntity/cbc:RegistrationName"/>)</assert>

      <assert id="ibr-tdd-84" flag="fatal" test="pxc:sameValue($tddBuyer/cac:PartyIdentification/cbc:ID, $srcBuyer/cac:PartyIdentification/cbc:ID)">[ibr-tdd-84] The Buyer identifier (ibt-046) (<value-of select="$tddBuyer/cac:PartyIdentification/cbc:ID"/>) MUST match the source document (<value-of select="$srcBuyer/cac:PartyIdentification/cbc:ID"/>)</assert>

      <assert id="ibr-tdd-85" flag="fatal" test="pxc:sameValue($tddBuyer/cac:PartyIdentification/cbc:ID/@schemeID, $srcBuyer/cac:PartyIdentification/cbc:ID/@schemeID)">[ibr-tdd-85] The Buyer identifier Scheme identifier (ibt-046-1) (<value-of select="$tddBuyer/cac:PartyIdentification/cbc:ID/@schemeID"/>) MUST match the source document (<value-of select="$srcBuyer/cac:PartyIdentification/cbc:ID/@schemeID"/>)</assert>

      <assert id="ibr-tdd-86" flag="fatal" test="pxc:sameValue($tddBuyer/cac:PartyTaxScheme/cbc:CompanyID, $srcBuyerVat/cbc:CompanyID)">[ibr-tdd-86] The Buyer VAT identifier (ibt-048) (<value-of select="$tddBuyer/cac:PartyTaxScheme/cbc:CompanyID"/>) MUST match the source document (<value-of select="$srcBuyerVat/cbc:CompanyID"/>)</assert>

      <assert id="ibr-tdd-87" flag="fatal" test="pxc:sameValue($tddBuyer/cac:PartyTaxScheme/cac:TaxScheme/cbc:ID, $srcBuyerVat/cac:TaxScheme/cbc:ID)">[ibr-tdd-87] The Buyer Tax scheme code (ibt-048-1) (<value-of select="$tddBuyer/cac:PartyTaxScheme/cac:TaxScheme/cbc:ID"/>) MUST match the source document (<value-of select="$srcBuyerVat/cac:TaxScheme/cbc:ID"/>)</assert>

      <assert id="ibr-tdd-88" flag="fatal" test="pxc:sameValue($tddBuyer/cac:PartyLegalEntity/cbc:RegistrationName, $srcBuyer/cac:PartyLegalEntity/cbc:RegistrationName)">[ibr-tdd-88] The Buyer name (ibt-044) (<value-of select="$tddBuyer/cac:PartyLegalEntity/cbc:RegistrationName"/>) MUST match the source document (<value-of select="$srcBuyer/cac:PartyLegalEntity/cbc:RegistrationName"/>)</assert>
    </rule>
  </pattern>
</schema>