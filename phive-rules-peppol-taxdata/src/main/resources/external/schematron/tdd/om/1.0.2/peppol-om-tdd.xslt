<?xml version="1.0" encoding="UTF-8" standalone="no"?>
<xsl:stylesheet xmlns:svrl="http://purl.oclc.org/dsdl/svrl" xmlns:cac="urn:oasis:names:specification:ubl:schema:xsd:CommonAggregateComponents-2" xmlns:cbc="urn:oasis:names:specification:ubl:schema:xsd:CommonBasicComponents-2" xmlns:cec="urn:oasis:names:specification:ubl:schema:xsd:CommonExtensionComponents-2" xmlns:cn="urn:oasis:names:specification:ubl:schema:xsd:CreditNote-2" xmlns:inv="urn:oasis:names:specification:ubl:schema:xsd:Invoice-2" xmlns:iso="http://purl.oclc.org/dsdl/schematron" xmlns:pxc="urn:peppol:xslt:custom-function" xmlns:pxs="urn:peppol:schema:om-taxdata:1.0" xmlns:saxon="http://saxon.sf.net/" xmlns:schold="http://www.ascc.net/xml/schematron" xmlns:xhtml="http://www.w3.org/1999/xhtml" xmlns:xs="http://www.w3.org/2001/XMLSchema" xmlns:xsd="http://www.w3.org/2001/XMLSchema" xmlns:xsl="http://www.w3.org/1999/XSL/Transform" version="2.0">
  <!-- Created with ph-schematron version of ISO Schematron XSLTs. -->
<!-- Implementers: please note that overriding process-prolog or process-root is 
    the preferred method for meta-stylesheets to use where possible. -->
<xsl:param name="archiveDirParameter" />
  <xsl:param name="archiveNameParameter" />
  <xsl:param name="fileNameParameter" />
  <xsl:param name="fileDirParameter" />
  <xsl:variable name="document-uri">
    <xsl:value-of select="document-uri(/)" />
  </xsl:variable>

<!--PHASES-->


<!--PROLOG-->
<xsl:output indent="yes" method="xml" omit-xml-declaration="no" standalone="yes" />

<!--XSD TYPES FOR XSLT2-->


<!--KEYS AND FUNCTIONS-->
<xsl:function as="xs:string" name="pxc:genPath">
    <xsl:param as="node()" name="node" />
    
    <xsl:sequence select="         string-join(for $ancestor in $node/ancestor-or-self::node()                     return                       if ($ancestor instance of element())                       then concat('/',                                   name($ancestor),                                   if (   count($ancestor/preceding-sibling::*[name() = name($ancestor)]) > 0                                       or count($ancestor/following-sibling::*[name() = name($ancestor)]) > 0)                                   then concat('[', count($ancestor/preceding-sibling::*[name() = name($ancestor)]) + 1, ']')                                   else ''                                   )                       else                         if ($ancestor instance of attribute())                         then concat('/@', name($ancestor))                         else ''                     , '')     " />
  </xsl:function>
  <xsl:function as="xs:boolean" name="pxc:sameValue">
    <xsl:param as="item()*" name="tdd" />
    <xsl:param as="item()*" name="src" />
    <xsl:sequence select="         if (empty($src)) then empty($tdd)         else if (empty($tdd)) then false()         else normalize-space(string($tdd[1])) = normalize-space(string($src[1]))     " />
  </xsl:function>
  <xsl:function as="xs:boolean" name="pxc:sameAmount">
    <xsl:param as="item()*" name="tdd" />
    <xsl:param as="item()*" name="src" />
    <xsl:sequence select="         if (empty($src)) then empty($tdd)         else if (empty($tdd)) then false()         else if (normalize-space(string($tdd[1])) castable as xs:decimal                  and normalize-space(string($src[1])) castable as xs:decimal)         then xs:decimal(normalize-space(string($tdd[1]))) = xs:decimal(normalize-space(string($src[1])))         else normalize-space(string($tdd[1])) = normalize-space(string($src[1]))     " />
  </xsl:function>
  <xsl:function as="xs:boolean" name="pxc:sameTime">
    <xsl:param as="item()*" name="tdd" />
    <xsl:param as="item()*" name="src" />
    <xsl:variable name="t" select="normalize-space(string($tdd[1]))" />
    <xsl:variable name="s" select="normalize-space(string($src[1]))" />
    <xsl:sequence select="         if (empty($src)) then empty($tdd)         else if (empty($tdd)) then false()         else if ($t castable as xs:time and $s castable as xs:time)         then deep-equal(timezone-from-time(xs:time($t)), timezone-from-time(xs:time($s)))              and adjust-time-to-timezone(xs:time($t), ()) = adjust-time-to-timezone(xs:time($s), ())         else $t = $s     " />
  </xsl:function>

<!--DEFAULT RULES-->


<!--MODE: SCHEMATRON-SELECT-FULL-PATH-->
<!--This mode can be used to generate an ugly though full XPath for locators-->
<xsl:template match="*" mode="schematron-select-full-path">
    <xsl:apply-templates mode="schematron-get-full-path" select="." />
  </xsl:template>

<!--MODE: SCHEMATRON-FULL-PATH-->
<!--This mode can be used to generate an ugly though full XPath for locators-->
<xsl:template match="*" mode="schematron-get-full-path">
    <xsl:apply-templates mode="schematron-get-full-path" select="parent::*" />
    <xsl:text>/</xsl:text>
    <xsl:choose>
      <xsl:when test="namespace-uri()=''">
        <xsl:value-of select="name()" />
      </xsl:when>
      <xsl:otherwise>
        <xsl:text>*:</xsl:text>
        <xsl:value-of select="local-name()" />
        <xsl:text>[namespace-uri()='</xsl:text>
        <xsl:value-of select="namespace-uri()" />
        <xsl:text>']</xsl:text>
      </xsl:otherwise>
    </xsl:choose>
    <xsl:variable name="preceding" select="count(preceding-sibling::*[local-name()=local-name(current())                                       and namespace-uri() = namespace-uri(current())])" />
    <xsl:text>[</xsl:text>
    <xsl:value-of select="1 + $preceding" />
    <xsl:text>]</xsl:text>
  </xsl:template>
  <xsl:template match="@*" mode="schematron-get-full-path">
    <xsl:apply-templates mode="schematron-get-full-path" select="parent::*" />
    <xsl:text>/</xsl:text>
    <xsl:choose>
      <xsl:when test="namespace-uri()=''">@<xsl:value-of select="name()" />
</xsl:when>
      <xsl:otherwise>
        <xsl:text>@*[local-name()='</xsl:text>
        <xsl:value-of select="local-name()" />
        <xsl:text>' and namespace-uri()='</xsl:text>
        <xsl:value-of select="namespace-uri()" />
        <xsl:text>']</xsl:text>
      </xsl:otherwise>
    </xsl:choose>
  </xsl:template>

<!--MODE: SCHEMATRON-FULL-PATH-2-->
<!--This mode can be used to generate prefixed XPath for humans-->
<xsl:template match="node() | @*" mode="schematron-get-full-path-2">
    <xsl:for-each select="ancestor-or-self::*">
      <xsl:text>/</xsl:text>
      <xsl:value-of select="name(.)" />
      <xsl:if test="preceding-sibling::*[name(.)=name(current())]">
        <xsl:text>[</xsl:text>
        <xsl:value-of select="count(preceding-sibling::*[name(.)=name(current())])+1" />
        <xsl:text>]</xsl:text>
      </xsl:if>
    </xsl:for-each>
    <xsl:if test="not(self::*)">
      <xsl:text />/@<xsl:value-of select="name(.)" />
    </xsl:if>
  </xsl:template>
  <!--MODE: SCHEMATRON-FULL-PATH-3-->
<!--This mode can be used to generate prefixed XPath for humans 
	(Top-level element has index)-->
<xsl:template match="node() | @*" mode="schematron-get-full-path-3">
    <xsl:for-each select="ancestor-or-self::*">
      <xsl:text>/</xsl:text>
      <xsl:value-of select="name(.)" />
      <xsl:if test="parent::*">
        <xsl:text>[</xsl:text>
        <xsl:value-of select="count(preceding-sibling::*[name(.)=name(current())])+1" />
        <xsl:text>]</xsl:text>
      </xsl:if>
    </xsl:for-each>
    <xsl:if test="not(self::*)">
      <xsl:text />/@<xsl:value-of select="name(.)" />
    </xsl:if>
  </xsl:template>

<!--MODE: GENERATE-ID-FROM-PATH -->
<xsl:template match="/" mode="generate-id-from-path" />
  <xsl:template match="text()" mode="generate-id-from-path">
    <xsl:apply-templates mode="generate-id-from-path" select="parent::*" />
    <xsl:value-of select="concat('.text-', 1+count(preceding-sibling::text()), '-')" />
  </xsl:template>
  <xsl:template match="comment()" mode="generate-id-from-path">
    <xsl:apply-templates mode="generate-id-from-path" select="parent::*" />
    <xsl:value-of select="concat('.comment-', 1+count(preceding-sibling::comment()), '-')" />
  </xsl:template>
  <xsl:template match="processing-instruction()" mode="generate-id-from-path">
    <xsl:apply-templates mode="generate-id-from-path" select="parent::*" />
    <xsl:value-of select="concat('.processing-instruction-', 1+count(preceding-sibling::processing-instruction()), '-')" />
  </xsl:template>
  <xsl:template match="@*" mode="generate-id-from-path">
    <xsl:apply-templates mode="generate-id-from-path" select="parent::*" />
    <xsl:value-of select="concat('.@', name())" />
  </xsl:template>
  <xsl:template match="*" mode="generate-id-from-path" priority="-0.5">
    <xsl:apply-templates mode="generate-id-from-path" select="parent::*" />
    <xsl:text>.</xsl:text>
    <xsl:value-of select="concat('.',name(),'-',1+count(preceding-sibling::*[name()=name(current())]),'-')" />
  </xsl:template>

<!--MODE: GENERATE-ID-2 -->
<xsl:template match="/" mode="generate-id-2">U</xsl:template>
  <xsl:template match="*" mode="generate-id-2" priority="2">
    <xsl:text>U</xsl:text>
    <xsl:number count="*" level="multiple" />
  </xsl:template>
  <xsl:template match="node()" mode="generate-id-2">
    <xsl:text>U.</xsl:text>
    <xsl:number count="*" level="multiple" />
    <xsl:text>n</xsl:text>
    <xsl:number count="node()" />
  </xsl:template>
  <xsl:template match="@*" mode="generate-id-2">
    <xsl:text>U.</xsl:text>
    <xsl:number count="*" level="multiple" />
    <xsl:text>_</xsl:text>
    <xsl:value-of select="string-length(local-name(.))" />
    <xsl:text>_</xsl:text>
    <xsl:value-of select="translate(name(),':','.')" />
  </xsl:template>
  <!--Strip characters-->
  <xsl:template match="text()" priority="-1" />

<!--SCHEMA SETUP-->
<xsl:template match="/">
    <svrl:schematron-output schemaVersion="" title="OpenPeppol OM TDD Schematron">
      <xsl:comment>
        <xsl:value-of select="$archiveDirParameter" />   
		 <xsl:value-of select="$archiveNameParameter" />  
		 <xsl:value-of select="$fileNameParameter" />  
		 <xsl:value-of select="$fileDirParameter" />
      </xsl:comment>
      <svrl:text>
    These are the Schematron rules for the OpenPeppol OM TDD.

    Author:
      Susheel Kumar
  </svrl:text>
      <svrl:ns-prefix-in-attribute-values prefix="cac" uri="urn:oasis:names:specification:ubl:schema:xsd:CommonAggregateComponents-2" />
      <svrl:ns-prefix-in-attribute-values prefix="cbc" uri="urn:oasis:names:specification:ubl:schema:xsd:CommonBasicComponents-2" />
      <svrl:ns-prefix-in-attribute-values prefix="cec" uri="urn:oasis:names:specification:ubl:schema:xsd:CommonExtensionComponents-2" />
      <svrl:ns-prefix-in-attribute-values prefix="pxs" uri="urn:peppol:schema:om-taxdata:1.0" />
      <svrl:ns-prefix-in-attribute-values prefix="inv" uri="urn:oasis:names:specification:ubl:schema:xsd:Invoice-2" />
      <svrl:ns-prefix-in-attribute-values prefix="cn" uri="urn:oasis:names:specification:ubl:schema:xsd:CreditNote-2" />
      <svrl:ns-prefix-in-attribute-values prefix="pxc" uri="urn:peppol:xslt:custom-function" />
      <svrl:active-pattern>
        <xsl:attribute name="documents">
          <xsl:value-of select="document-uri(/)" />
        </xsl:attribute>
        <xsl:attribute name="id">default</xsl:attribute>
        <xsl:attribute name="name">default</xsl:attribute>
      </svrl:active-pattern>
      <xsl:apply-templates mode="M13" select="/" />
      <svrl:active-pattern>
        <xsl:attribute name="documents">
          <xsl:value-of select="document-uri(/)" />
        </xsl:attribute>
        <xsl:attribute name="id">source-consistency</xsl:attribute>
        <xsl:attribute name="name">source-consistency</xsl:attribute>
      </svrl:active-pattern>
      <xsl:apply-templates mode="M14" select="/" />
    </svrl:schematron-output>
  </xsl:template>

<!--SCHEMATRON PATTERNS-->
<svrl:text>OpenPeppol OM TDD Schematron</svrl:text>

<!--PATTERN default-->
<xsl:variable name="cl_dtc" select="' S R D '" />
  <xsl:variable name="cl_ds" select="' D IP INP '" />
  <xsl:variable name="cl_rr" select="' 01 02 '" />
  <xsl:variable name="cl_currency" select="' AED AFN ALL AMD AOA ARS AUD AWG AZN BAM BBD BDT BHD BIF BMD BND BOB BOV BRL BSD BTN BWP BYN BZD CAD CDF CHE CHF CHW CLF CLP CNH CNY COP COU CRC CUP CVE CZK DJF DKK DOP DZD EGP ERN ETB EUR FJD FKP GBP GEL GHS GIP GMD GNF GTQ GYD HKD HNL HTG HUF IDR ILS INR IQD IRR ISK JMD JOD JPY KES KGS KHR KMF KPW KRW KWD KYD KZT LAK LBP LKR LRD LSL LYD MAD MDL MGA MKD MMK MNT MOP MRU MUR MVR MWK MXN MXV MYR MZN NAD NGN NIO NOK NPR NZD OMR PAB PEN PGK PHP PKR PLN PYG QAR RON RSD RUB RWF SAR SBD SCR SDG SEK SGD SHP SLE SOS SRD SSP STN SVC SYP SZL THB TJS TMT TND TOP TRY TTD TWD TZS UAH UGX USD USN UYI UYU UYW UZS VED VES VND VUV WST XAF XAG XAU XBA XBB XBC XBD XCD XCG XDR XOF XPD XPF XPT XSU XTS XUA XXX YER ZAR ZMW ZWG '" />
  <xsl:variable name="cl_eas" select="' 0002 0007 0009 0037 0060 0088 0096 0097 0106 0130 0135 0142 0151 0154 0158 0177 0183 0184 0188 0190 0191 0192 0193 0195 0196 0198 0199 0200 0201 0202 0204 0208 0209 0210 0211 0212 0213 0215 0216 0218 0221 0230 0235 0240 0242 0244 0245 0246 0248 9910 9913 9914 9915 9918 9919 9920 9922 9923 9924 9925 9926 9927 9928 9929 9930 9931 9932 9933 9934 9935 9936 9937 9938 9939 9940 9941 9942 9943 9944 9945 9946 9947 9948 9949 9950 9951 9952 9953 9957 9959 9960 '" />
  <xsl:variable name="cl_icd" select="' 0002 0003 0004 0005 0006 0007 0008 0009 0010 0011 0012 0013 0014 0015 0016 0017 0018 0019 0020 0021 0022 0023 0024 0025 0026 0027 0028 0029 0030 0031 0032 0033 0034 0035 0036 0037 0038 0039 0040 0041 0042 0043 0044 0045 0046 0047 0048 0049 0050 0051 0052 0053 0054 0055 0056 0057 0058 0059 0060 0061 0062 0063 0064 0065 0066 0067 0068 0069 0070 0071 0072 0073 0074 0075 0076 0077 0078 0079 0080 0081 0082 0083 0084 0085 0086 0087 0088 0089 0090 0091 0093 0094 0095 0096 0097 0098 0099 0100 0101 0102 0104 0105 0106 0107 0108 0109 0110 0111 0112 0113 0114 0115 0116 0117 0118 0119 0120 0121 0122 0123 0124 0125 0126 0127 0128 0129 0130 0131 0132 0133 0134 0135 0136 0137 0138 0139 0140 0141 0142 0143 0144 0145 0146 0147 0148 0149 0150 0151 0152 0153 0154 0155 0156 0157 0158 0159 0160 0161 0162 0163 0164 0165 0166 0167 0168 0169 0170 0171 0172 0173 0174 0175 0176 0177 0178 0179 0180 0183 0184 0185 0186 0187 0188 0189 0190 0191 0192 0193 0194 0195 0196 0197 0198 0199 0200 0201 0202 0203 0204 0205 0206 0207 0208 0209 0210 0211 0212 0213 0214 0215 0216 0217 0218 0219 0220 0221 0222 0223 0224 0225 0226 0227 0228 0229 0230 0231 0232 0233 0234 0235 0236 0237 0238 0239 0240 0241 0242 0243 0244 0245 0246 0247 0248 0249 0250 0251 '" />
  <xsl:variable name="cl_uncl1001_inv" select="' 71 80 82 84 102 218 219 331 380 382 383 386 388 389 393 395 480 553 575 623 780 817 870 875 876 877 '" />
  <xsl:variable name="cl_uncl1001_cn" select="' 81 83 261 381 396 532 '" />
  <xsl:variable name="srcDoc" select="(/pxs:TaxData/pxs:ReportedTransaction/pxs:SourceDocument/cec:ExtensionContent/inv:Invoice                             | /pxs:TaxData/pxs:ReportedTransaction/pxs:SourceDocument/cec:ExtensionContent/cn:CreditNote)[1]" />
  <xsl:variable name="txnType" select="normalize-space(($srcDoc/cbc:InvoiceTypeCode/@name | $srcDoc/cbc:CreditNoteTypeCode/@name)[1])" />
  <xsl:variable name="isValidBitString" select="matches($txnType, '^[01]{20}$')" />
  <xsl:variable name="txnSafe" select="if ($isValidBitString) then $txnType else 'XXXXXXXXXXXXXXXXXXXX'" />
  <xsl:variable name="isImportRCM" select="substring($txnSafe,9,1) = '1'" />
  <xsl:variable name="isProfitMarginSelf" select="substring($txnSafe,11,1) = '1'" />
  <xsl:variable name="isImportGoods" select="substring($txnSafe,13,1) = '1'" />
  <xsl:variable name="sellerTaxIdExempt" select="$isImportGoods or $isImportRCM or $isProfitMarginSelf" />

	<!--RULE -->
<xsl:template match="/pxs:TaxData" mode="M13" priority="1020">
    <svrl:fired-rule context="/pxs:TaxData" />
    <xsl:variable name="dtc" select="normalize-space(pxs:DocumentTypeCode[1])" />
    <xsl:variable name="ds" select="normalize-space(pxs:DocumentScope[1])" />
    <xsl:variable name="rr" select="normalize-space(pxs:ReporterRole[1])" />
    <xsl:variable name="rtCount" select="count(pxs:ReportedTransaction)" />

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="normalize-space(cbc:CustomizationID[1]) = 'urn:peppol:taxdata:om-1'" />
      <xsl:otherwise>
        <svrl:failed-assert test="normalize-space(cbc:CustomizationID[1]) = 'urn:peppol:taxdata:om-1'">
          <xsl:attribute name="id">ibr-tdd-01</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-01] The Specification identifier (tdt-001) MUST use the value 'urn:peppol:taxdata:om-1'</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="normalize-space(cbc:ProfileID[1]) = 'urn:peppol:taxreporting'" />
      <xsl:otherwise>
        <svrl:failed-assert test="normalize-space(cbc:ProfileID[1]) = 'urn:peppol:taxreporting'">
          <xsl:attribute name="id">ibr-tdd-02</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-02] The Business process type (tdt-002) MUST use the value 'urn:peppol:taxreporting'</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="not(exists(cbc:ID))" />
      <xsl:otherwise>
        <svrl:failed-assert test="not(exists(cbc:ID))">
          <xsl:attribute name="id">ibr-tdd-03</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-03] Only XML elements defined in this specification are allowed to be used</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="exists(cbc:UUID)" />
      <xsl:otherwise>
        <svrl:failed-assert test="exists(cbc:UUID)">
          <xsl:attribute name="id">ibr-tdd-58</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-58] The Tax Data Document UUID (tdt-003) MUST be present.</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="not(exists(cbc:UUID)) or matches(normalize-space(cbc:UUID[1]),'^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-4[0-9a-fA-F]{3}-[89abAB][0-9a-fA-F]{3}-[0-9a-fA-F]{12}$')" />
      <xsl:otherwise>
        <svrl:failed-assert test="not(exists(cbc:UUID)) or matches(normalize-space(cbc:UUID[1]),'^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-4[0-9a-fA-F]{3}-[89abAB][0-9a-fA-F]{3}-[0-9a-fA-F]{12}$')">
          <xsl:attribute name="id">ibr-tdd-89</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-89] The Tax Data Document UUID (tdt-003) MUST be a valid UUID version 4.</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="string-length(normalize-space(cbc:IssueDate[1])) = 10" />
      <xsl:otherwise>
        <svrl:failed-assert test="string-length(normalize-space(cbc:IssueDate[1])) = 10">
          <xsl:attribute name="id">ibr-tdd-04</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-04] The Tax Data Document issue date (tdt-004) MUST NOT contain timezone information</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="matches(normalize-space(cbc:IssueTime[1]), '^(([01][0-9]|2[0-3]):[0-5][0-9]:[0-5][0-9]|24:00:00)(\.[0-9]+)?(Z|[+-][0-9]{2}:[0-9]{2})$')" />
      <xsl:otherwise>
        <svrl:failed-assert test="matches(normalize-space(cbc:IssueTime[1]), '^(([01][0-9]|2[0-3]):[0-5][0-9]:[0-5][0-9]|24:00:00)(\.[0-9]+)?(Z|[+-][0-9]{2}:[0-9]{2})$')">
          <xsl:attribute name="id">ibr-tdd-05</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-05] The Tax Data Document issue time (tdt-005) MUST be a valid time with time zone (hh:mm:ss followed by Z or a UTC offset such as +04:00)</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="not(contains($dtc, ' ')) and contains($cl_dtc, concat(' ', $dtc, ' '))" />
      <xsl:otherwise>
        <svrl:failed-assert test="not(contains($dtc, ' ')) and contains($cl_dtc, concat(' ', $dtc, ' '))">
          <xsl:attribute name="id">ibr-tdd-06</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-06] The Tax Data Document type code (tdt-006) (<xsl:text />
            <xsl:value-of select="$dtc" />
            <xsl:text />) MUST be coded according to the code list</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="not(contains($ds, ' ')) and contains($cl_ds, concat(' ', $ds, ' '))" />
      <xsl:otherwise>
        <svrl:failed-assert test="not(contains($ds, ' ')) and contains($cl_ds, concat(' ', $ds, ' '))">
          <xsl:attribute name="id">ibr-tdd-07</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-07] The Report scope (tdt-011) (<xsl:text />
            <xsl:value-of select="$ds" />
            <xsl:text />) MUST be coded according to the code list</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="not(contains($rr, ' ')) and contains($cl_rr, concat(' ', $rr, ' '))" />
      <xsl:otherwise>
        <svrl:failed-assert test="not(contains($rr, ' ')) and contains($cl_rr, concat(' ', $rr, ' '))">
          <xsl:attribute name="id">ibr-tdd-08</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-08] The Reporter's role (tdt-010) (<xsl:text />
            <xsl:value-of select="$rr" />
            <xsl:text />) MUST be coded according to the code list</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="$rtCount = 1" />
      <xsl:otherwise>
        <svrl:failed-assert test="$rtCount = 1">
          <xsl:attribute name="id">ibr-tdd-09</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-09] Exactly one REPORTED TRANSACTION (tdg-01) MUST be present but found <xsl:text />
            <xsl:value-of select="$rtCount" />
            <xsl:text /> instead</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>
    <xsl:apply-templates mode="M13" select="*" />
  </xsl:template>

	<!--RULE -->
<xsl:template match="/pxs:TaxData/pxs:ReportingParty" mode="M13" priority="1019">
    <svrl:fired-rule context="/pxs:TaxData/pxs:ReportingParty" />

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="every $child in ('MarkCareIndicator', 'MarkAttentionIndicator', 'WebsiteURI', 'LogoReferenceID', 'IndustryClassificationCode',                                                                   'PartyIdentification', 'PartyName', 'Language', 'PostalAddress', 'PhysicalLocation', 'PartyTaxScheme',                                                                   'PartyLegalEntity', 'Contact', 'Person', 'AgentParty', 'ServiceProviderParty', 'PowerOfAttorney', 'FinancialAccount')                                                     satisfies count (*[local-name(.) = $child]) = 0" />
      <xsl:otherwise>
        <svrl:failed-assert test="every $child in ('MarkCareIndicator', 'MarkAttentionIndicator', 'WebsiteURI', 'LogoReferenceID', 'IndustryClassificationCode', 'PartyIdentification', 'PartyName', 'Language', 'PostalAddress', 'PhysicalLocation', 'PartyTaxScheme', 'PartyLegalEntity', 'Contact', 'Person', 'AgentParty', 'ServiceProviderParty', 'PowerOfAttorney', 'FinancialAccount') satisfies count (*[local-name(.) = $child]) = 0">
          <xsl:attribute name="id">ibr-tdd-10</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-10] Only XML elements defined in this specification are allowed to be used</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="exists(cbc:EndpointID)" />
      <xsl:otherwise>
        <svrl:failed-assert test="exists(cbc:EndpointID)">
          <xsl:attribute name="id">ibr-tdd-11</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-11] Reporter's electronic address (tdt-007) MUST be present</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="exists(cbc:EndpointID/@schemeID)" />
      <xsl:otherwise>
        <svrl:failed-assert test="exists(cbc:EndpointID/@schemeID)">
          <xsl:attribute name="id">ibr-tdd-12</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-12] Reporter's electronic address Scheme identifier (tdt-007-1) MUST be present</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="every $s in cbc:EndpointID/@schemeID satisfies                                                    (not(contains(normalize-space($s), ' ')) and contains($cl_eas, concat(' ', normalize-space($s), ' ')))" />
      <xsl:otherwise>
        <svrl:failed-assert test="every $s in cbc:EndpointID/@schemeID satisfies (not(contains(normalize-space($s), ' ')) and contains($cl_eas, concat(' ', normalize-space($s), ' ')))">
          <xsl:attribute name="id">ibr-tdd-13</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-13] Reporter's electronic address Scheme identifier (tdt-007-1) (<xsl:text />
            <xsl:value-of select="cbc:EndpointID/@schemeID" />
            <xsl:text />) MUST be coded according to the EAS code list</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="every $e in cbc:EndpointID[normalize-space(@schemeID) = '0248'] satisfies                                                    (matches(normalize-space($e), '^OM[0-9]{9}[0-9X]$') or matches(normalize-space($e), '^99777[0-9]{7}$'))" />
      <xsl:otherwise>
        <svrl:failed-assert test="every $e in cbc:EndpointID[normalize-space(@schemeID) = '0248'] satisfies (matches(normalize-space($e), '^OM[0-9]{9}[0-9X]$') or matches(normalize-space($e), '^99777[0-9]{7}$'))">
          <xsl:attribute name="id">ibr-tdd-99</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-99] Reporter's electronic address (tdt-007) with the scheme identifier '0248' MUST be 'OM' followed by exactly 10 characters, where the first 9 are digits and the last is a digit or 'X', or an OTA substitute identifier: '99777' followed by 7 digits</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>
    <xsl:apply-templates mode="M13" select="*" />
  </xsl:template>

	<!--RULE -->
<xsl:template match="/pxs:TaxData/pxs:ReceivingParty" mode="M13" priority="1018">
    <svrl:fired-rule context="/pxs:TaxData/pxs:ReceivingParty" />

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="every $child in ('MarkCareIndicator', 'MarkAttentionIndicator', 'WebsiteURI', 'LogoReferenceID', 'IndustryClassificationCode',                                                                   'PartyIdentification', 'PartyName', 'Language', 'PostalAddress', 'PhysicalLocation', 'PartyTaxScheme',                                                                   'PartyLegalEntity', 'Contact', 'Person', 'AgentParty', 'ServiceProviderParty', 'PowerOfAttorney', 'FinancialAccount')                                                     satisfies count (*[local-name(.) = $child]) = 0" />
      <xsl:otherwise>
        <svrl:failed-assert test="every $child in ('MarkCareIndicator', 'MarkAttentionIndicator', 'WebsiteURI', 'LogoReferenceID', 'IndustryClassificationCode', 'PartyIdentification', 'PartyName', 'Language', 'PostalAddress', 'PhysicalLocation', 'PartyTaxScheme', 'PartyLegalEntity', 'Contact', 'Person', 'AgentParty', 'ServiceProviderParty', 'PowerOfAttorney', 'FinancialAccount') satisfies count (*[local-name(.) = $child]) = 0">
          <xsl:attribute name="id">ibr-tdd-14</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-14] Only XML elements defined in this specification are allowed to be used</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="exists(cbc:EndpointID)" />
      <xsl:otherwise>
        <svrl:failed-assert test="exists(cbc:EndpointID)">
          <xsl:attribute name="id">ibr-tdd-15</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-15] Receiver's electronic address (tdt-008) MUST be present</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="exists(cbc:EndpointID/@schemeID)" />
      <xsl:otherwise>
        <svrl:failed-assert test="exists(cbc:EndpointID/@schemeID)">
          <xsl:attribute name="id">ibr-tdd-16</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-16] Receiver's electronic address Scheme identifier (tdt-008-1) MUST be present</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="every $s in cbc:EndpointID/@schemeID satisfies normalize-space($s) = '0242'" />
      <xsl:otherwise>
        <svrl:failed-assert test="every $s in cbc:EndpointID/@schemeID satisfies normalize-space($s) = '0242'">
          <xsl:attribute name="id">ibr-tdd-17</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-17] Receiver's electronic address Scheme identifier (tdt-008-1) MUST refer to an SPID ('0242')</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>
    <xsl:apply-templates mode="M13" select="*" />
  </xsl:template>

	<!--RULE -->
<xsl:template match="/pxs:TaxData/pxs:ReportersRepresentative" mode="M13" priority="1017">
    <svrl:fired-rule context="/pxs:TaxData/pxs:ReportersRepresentative" />
    <xsl:variable name="pidCount" select="count(cac:PartyIdentification)" />

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="every $child in ('MarkCareIndicator', 'MarkAttentionIndicator', 'WebsiteURI', 'EndpointID', 'LogoReferenceID',                                                                    'IndustryClassificationCode', 'PartyName', 'Language', 'PostalAddress', 'PhysicalLocation', 'PartyTaxScheme',                                                                   'PartyLegalEntity', 'Contact', 'Person', 'AgentParty', 'ServiceProviderParty', 'PowerOfAttorney', 'FinancialAccount')                                                     satisfies count (*[local-name(.) = $child]) = 0" />
      <xsl:otherwise>
        <svrl:failed-assert test="every $child in ('MarkCareIndicator', 'MarkAttentionIndicator', 'WebsiteURI', 'EndpointID', 'LogoReferenceID', 'IndustryClassificationCode', 'PartyName', 'Language', 'PostalAddress', 'PhysicalLocation', 'PartyTaxScheme', 'PartyLegalEntity', 'Contact', 'Person', 'AgentParty', 'ServiceProviderParty', 'PowerOfAttorney', 'FinancialAccount') satisfies count (*[local-name(.) = $child]) = 0">
          <xsl:attribute name="id">ibr-tdd-18</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-18] Only XML elements defined in this specification are allowed to be used</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="$pidCount = 1" />
      <xsl:otherwise>
        <svrl:failed-assert test="$pidCount = 1">
          <xsl:attribute name="id">ibr-tdd-19</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-19] Exactly one Reporter's Representative ID (tdt-009) MUST be present but found <xsl:text />
            <xsl:value-of select="$pidCount" />
            <xsl:text /> instead</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>
    <xsl:apply-templates mode="M13" select="*" />
  </xsl:template>

	<!--RULE -->
<xsl:template match="/pxs:TaxData/pxs:ReportersRepresentative/cac:PartyIdentification" mode="M13" priority="1016">
    <svrl:fired-rule context="/pxs:TaxData/pxs:ReportersRepresentative/cac:PartyIdentification" />

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="exists(cbc:ID/@schemeID)" />
      <xsl:otherwise>
        <svrl:failed-assert test="exists(cbc:ID/@schemeID)">
          <xsl:attribute name="id">ibr-tdd-20</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-20] Reporter's Representative ID Scheme identifier (tdt-009-1) MUST be present</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="every $s in cbc:ID/@schemeID satisfies normalize-space($s) = '0242'" />
      <xsl:otherwise>
        <svrl:failed-assert test="every $s in cbc:ID/@schemeID satisfies normalize-space($s) = '0242'">
          <xsl:attribute name="id">ibr-tdd-21</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-21] Reporter's Representative ID Scheme identifier (tdt-009-1) MUST refer to an SPID ('0242')</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>
    <xsl:apply-templates mode="M13" select="*" />
  </xsl:template>

	<!--RULE -->
<xsl:template match="/pxs:TaxData/pxs:ReportedTransaction" mode="M13" priority="1015">
    <svrl:fired-rule context="/pxs:TaxData/pxs:ReportedTransaction" />

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="exists(cbc:IssueDate) and string-length(normalize-space(cbc:IssueDate[1])) = 10" />
      <xsl:otherwise>
        <svrl:failed-assert test="exists(cbc:IssueDate) and string-length(normalize-space(cbc:IssueDate[1])) = 10">
          <xsl:attribute name="id">ibr-tdd-59</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-59] The Invoice receipt date (tdom-04), the date when the invoice or invoice data was received by C2 from C1 (Reporter's role 01) or by C3 from C2 (Reporter's role 02), MUST be present and MUST NOT contain time zone information</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="matches(normalize-space(cbc:IssueTime[1]), '^(([01][0-9]|2[0-3]):[0-5][0-9]:[0-5][0-9]|24:00:00)(\.[0-9]+)?(Z|[+-][0-9]{2}:[0-9]{2})$')" />
      <xsl:otherwise>
        <svrl:failed-assert test="matches(normalize-space(cbc:IssueTime[1]), '^(([01][0-9]|2[0-3]):[0-5][0-9]:[0-5][0-9]|24:00:00)(\.[0-9]+)?(Z|[+-][0-9]{2}:[0-9]{2})$')">
          <xsl:attribute name="id">ibr-tdd-60</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-60] The Invoice receipt time (tdom-05), the time when the invoice or invoice data was received by C2 from C1 (Reporter's role 01) or by C3 from C2 (Reporter's role 02), MUST be present and MUST be a valid time with time zone (hh:mm:ss followed by Z or a UTC offset such as +04:00)</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="exists(pxs:ReportedDocument)" />
      <xsl:otherwise>
        <svrl:failed-assert test="exists(pxs:ReportedDocument)">
          <xsl:attribute name="id">ibr-tdd-22</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-22] The REPORTED DOCUMENT (tdg-02) MUST be present</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="count(pxs:CustomContent[normalize-space((cbc:ID)[1]) = 'btom-020']) &lt;= 1" />
      <xsl:otherwise>
        <svrl:failed-assert test="count(pxs:CustomContent[normalize-space((cbc:ID)[1]) = 'btom-020']) &lt;= 1">
          <xsl:attribute name="id">ibr-tdd-90</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-90] The Total amount due (profit margin) (btom-020) MUST NOT be reported more than once</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="exists(pxs:SourceDocument)" />
      <xsl:otherwise>
        <svrl:failed-assert test="exists(pxs:SourceDocument)">
          <xsl:attribute name="id">ibr-tdd-23</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-23] The SOURCE DOCUMENT (tdg-03) MUST be present</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>
    <xsl:apply-templates mode="M13" select="*" />
  </xsl:template>

	<!--RULE -->
<xsl:template match="/pxs:TaxData/pxs:ReportedTransaction/pxs:ReportedDocument" mode="M13" priority="1014">
    <svrl:fired-rule context="/pxs:TaxData/pxs:ReportedTransaction/pxs:ReportedDocument" />
    <xsl:variable name="currentPath" select="pxc:genPath(.)" />
    <xsl:variable name="has_dcc" select="exists(cbc:DocumentCurrencyCode)" />
    <xsl:variable name="dcc" select="normalize-space(cbc:DocumentCurrencyCode[1])" />
    <xsl:variable name="has_tcc" select="exists(cbc:TaxCurrencyCode)" />
    <xsl:variable name="tcc" select="normalize-space(cbc:TaxCurrencyCode[1])" />
    <xsl:variable name="dtc" select="normalize-space(pxs:DocumentTypeCode[1])" />
    <xsl:variable name="currencyCount" select="if ($has_tcc) then (2) else (1)" />
    <xsl:variable name="ttCount" select="count(cac:TaxTotal)" />
    <xsl:variable name="mtCount" select="count(pxs:MonetaryTotal)" />

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="exists(cbc:CustomizationID)" />
      <xsl:otherwise>
        <svrl:failed-assert test="exists(cbc:CustomizationID)">
          <xsl:attribute name="id">ibr-tdd-24</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-24] The Specification identifier (ibt-024) MUST be present</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="exists(cbc:ProfileID)" />
      <xsl:otherwise>
        <svrl:failed-assert test="exists(cbc:ProfileID)">
          <xsl:attribute name="id">ibr-tdd-25</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-25] The Business process type (ibt-023) MUST be present</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="exists(cbc:ID)" />
      <xsl:otherwise>
        <svrl:failed-assert test="exists(cbc:ID)">
          <xsl:attribute name="id">ibr-tdd-26</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-26] The Invoice number (ibt-001) MUST be present</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="matches(normalize-space(cbc:UUID[1]),'^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-5[0-9a-fA-F]{3}-[89abAB][0-9a-fA-F]{3}-[0-9a-fA-F]{12}$')" />
      <xsl:otherwise>
        <svrl:failed-assert test="matches(normalize-space(cbc:UUID[1]),'^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-5[0-9a-fA-F]{3}-[89abAB][0-9a-fA-F]{3}-[0-9a-fA-F]{12}$')">
          <xsl:attribute name="id">ibr-tdd-27</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-27] The Unique Identifier Number (btom-002) MUST be present and MUST be a valid UUID version 5.</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="exists(cbc:IssueDate)" />
      <xsl:otherwise>
        <svrl:failed-assert test="exists(cbc:IssueDate)">
          <xsl:attribute name="id">ibr-tdd-28</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-28] The Invoice issue date (ibt-002) MUST be present</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="exists(pxs:DocumentTypeCode)" />
      <xsl:otherwise>
        <svrl:failed-assert test="exists(pxs:DocumentTypeCode)">
          <xsl:attribute name="id">ibr-tdd-29</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-29] The Invoice type code (ibt-003) MUST be present</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="not(exists(pxs:DocumentTypeCode)) or                                                  ($dtc != '' and not(contains($dtc, ' ')) and contains(concat($cl_uncl1001_inv, $cl_uncl1001_cn), concat(' ', $dtc, ' ')))" />
      <xsl:otherwise>
        <svrl:failed-assert test="not(exists(pxs:DocumentTypeCode)) or ($dtc != '' and not(contains($dtc, ' ')) and contains(concat($cl_uncl1001_inv, $cl_uncl1001_cn), concat(' ', $dtc, ' ')))">
          <xsl:attribute name="id">ibr-tdd-91</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-91] The Invoice type code (ibt-003) (<xsl:text />
            <xsl:value-of select="$dtc" />
            <xsl:text />) MUST be coded according to the UNTDID 1001 code list</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="exists(cbc:DocumentCurrencyCode)" />
      <xsl:otherwise>
        <svrl:failed-assert test="exists(cbc:DocumentCurrencyCode)">
          <xsl:attribute name="id">ibr-tdd-30</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-30] The Document currency code (ibt-005) MUST be present</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="not($has_dcc) or (not(contains($dcc, ' ')) and contains($cl_currency, concat(' ', $dcc, ' ')))" />
      <xsl:otherwise>
        <svrl:failed-assert test="not($has_dcc) or (not(contains($dcc, ' ')) and contains($cl_currency, concat(' ', $dcc, ' ')))">
          <xsl:attribute name="id">ibr-tdd-30-1</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-30-1] The Document currency code (ibt-005) (<xsl:text />
            <xsl:value-of select="$dcc" />
            <xsl:text />) MUST be coded according to the code list</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="not($has_tcc) or $dcc != $tcc" />
      <xsl:otherwise>
        <svrl:failed-assert test="not($has_tcc) or $dcc != $tcc">
          <xsl:attribute name="id">ibr-tdd-31</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-31] The Accounting currency code (ibt-006) (<xsl:text />
            <xsl:value-of select="$tcc" />
            <xsl:text />) MUST be different from Document currency code (ibt-005) (<xsl:text />
            <xsl:value-of select="$dcc" />
            <xsl:text />)</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="not($has_tcc) or (not(contains($tcc, ' ')) and contains($cl_currency, concat(' ', $tcc, ' ')))" />
      <xsl:otherwise>
        <svrl:failed-assert test="not($has_tcc) or (not(contains($tcc, ' ')) and contains($cl_currency, concat(' ', $tcc, ' ')))">
          <xsl:attribute name="id">ibr-tdd-31-1</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-31-1] The Accounting currency code (ibt-006) (<xsl:text />
            <xsl:value-of select="$tcc" />
            <xsl:text />) MUST be coded according to the code list</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="exists(cac:AccountingSupplierParty)" />
      <xsl:otherwise>
        <svrl:failed-assert test="exists(cac:AccountingSupplierParty)">
          <xsl:attribute name="id">ibr-tdd-32</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-32] The SELLER (ibg-04) MUST be present</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="exists(cac:AccountingCustomerParty)" />
      <xsl:otherwise>
        <svrl:failed-assert test="exists(cac:AccountingCustomerParty)">
          <xsl:attribute name="id">ibr-tdd-33</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-33] The BUYER (ibg-07) MUST be present</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="$ttCount = $currencyCount" />
      <xsl:otherwise>
        <svrl:failed-assert test="$ttCount = $currencyCount">
          <xsl:attribute name="id">ibr-tdd-34</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-34] One Invoice total VAT amount (ibt-110) and, when the Accounting currency code (ibt-006) is given, one Invoice total VAT amount in tax accounting currency (ibt-111) MUST be provided</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="count(cac:TaxTotal[cbc:TaxAmount/@currencyID = $dcc]) = 1" />
      <xsl:otherwise>
        <svrl:failed-assert test="count(cac:TaxTotal[cbc:TaxAmount/@currencyID = $dcc]) = 1">
          <xsl:attribute name="id">ibr-tdd-35</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-35] Exactly 1 Invoice total VAT amount (ibt-110) MUST be provided for Document currency code (ibt-005) (<xsl:text />
            <xsl:value-of select="$dcc" />
            <xsl:text />)</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="not($has_tcc) or count(cac:TaxTotal[cbc:TaxAmount/@currencyID = $tcc]) = 1" />
      <xsl:otherwise>
        <svrl:failed-assert test="not($has_tcc) or count(cac:TaxTotal[cbc:TaxAmount/@currencyID = $tcc]) = 1">
          <xsl:attribute name="id">ibr-tdd-36</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-36] Exactly 1 Invoice total VAT amount in tax accounting currency (ibt-111) MUST be provided for Accounting currency code (ibt-006) (<xsl:text />
            <xsl:value-of select="$tcc" />
            <xsl:text />)</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="$mtCount = 1" />
      <xsl:otherwise>
        <svrl:failed-assert test="$mtCount = 1">
          <xsl:attribute name="id">ibr-tdd-37</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-37] Exactly 1 <xsl:text />
            <xsl:value-of select="$currentPath" />
            <xsl:text />/pxs:MonetaryTotal element MUST be present but found <xsl:text />
            <xsl:value-of select="$mtCount" />
            <xsl:text /> elements</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="$mtCount != 1 or count(pxs:MonetaryTotal[cbc:TaxExclusiveAmount/@currencyID = $dcc]) = 1" />
      <xsl:otherwise>
        <svrl:failed-assert test="$mtCount != 1 or count(pxs:MonetaryTotal[cbc:TaxExclusiveAmount/@currencyID = $dcc]) = 1">
          <xsl:attribute name="id">ibr-tdd-38</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-38] Exactly 1 <xsl:text />
            <xsl:value-of select="$currentPath" />
            <xsl:text />/pxs:MonetaryTotal element with an amount using Document Currency <xsl:text />
            <xsl:value-of select="$dcc" />
            <xsl:text />  MUST be present</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>
    <xsl:apply-templates mode="M13" select="*" />
  </xsl:template>

	<!--RULE -->
<xsl:template match="/pxs:TaxData/pxs:ReportedTransaction/pxs:ReportedDocument/cac:AccountingSupplierParty" mode="M13" priority="1013">
    <svrl:fired-rule context="/pxs:TaxData/pxs:ReportedTransaction/pxs:ReportedDocument/cac:AccountingSupplierParty" />
    <xsl:variable name="currentPath" select="pxc:genPath(.)" />

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="every $child in ('CustomerAssignedAccountID', 'DataSendingCapability',                                                                    'DespatchContact', 'AccountingContact', 'SellerContact')                                                     satisfies count (*[local-name(.) = $child]) = 0" />
      <xsl:otherwise>
        <svrl:failed-assert test="every $child in ('CustomerAssignedAccountID', 'DataSendingCapability', 'DespatchContact', 'AccountingContact', 'SellerContact') satisfies count (*[local-name(.) = $child]) = 0">
          <xsl:attribute name="id">ibr-tdd-39</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-39] Only XML elements defined in this specification are allowed to be used</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="exists(cac:Party)" />
      <xsl:otherwise>
        <svrl:failed-assert test="exists(cac:Party)">
          <xsl:attribute name="id">ibr-tdd-40</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-40] The <xsl:text />
            <xsl:value-of select="$currentPath" />
            <xsl:text />/cac:Party element MUST be present</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="count(cbc:AdditionalAccountID) &lt;= 1" />
      <xsl:otherwise>
        <svrl:failed-assert test="count(cbc:AdditionalAccountID) &lt;= 1">
          <xsl:attribute name="id">ibr-tdd-96</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-96] The Seller UUID (btom-004) MUST NOT be present more than once</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>
    <xsl:apply-templates mode="M13" select="*" />
  </xsl:template>

	<!--RULE -->
<xsl:template match="/pxs:TaxData/pxs:ReportedTransaction/pxs:ReportedDocument/cac:AccountingSupplierParty/cac:Party" mode="M13" priority="1012">
    <svrl:fired-rule context="/pxs:TaxData/pxs:ReportedTransaction/pxs:ReportedDocument/cac:AccountingSupplierParty/cac:Party" />
    <xsl:variable name="currentPath" select="pxc:genPath(.)" />
    <xsl:variable name="vatPts" select="cac:PartyTaxScheme[cac:TaxScheme/cbc:ID[normalize-space(.) = 'VAT']]" />
    <xsl:variable name="otherPts" select="cac:PartyTaxScheme[not(cac:TaxScheme/cbc:ID[normalize-space(.) = 'VAT'])]" />

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="every $child in ('MarkCareIndicator', 'MarkAttentionIndicator', 'WebsiteURI', 'LogoReferenceID', 'EndpointID',                                                                   'IndustryClassificationCode', 'PartyIdentification', 'PartyName', 'Language', 'PostalAddress', 'PhysicalLocation', 'Contact', 'Person', 'AgentParty', 'ServiceProviderParty', 'PowerOfAttorney', 'FinancialAccount')                                                    satisfies count (*[local-name(.) = $child]) = 0" />
      <xsl:otherwise>
        <svrl:failed-assert test="every $child in ('MarkCareIndicator', 'MarkAttentionIndicator', 'WebsiteURI', 'LogoReferenceID', 'EndpointID', 'IndustryClassificationCode', 'PartyIdentification', 'PartyName', 'Language', 'PostalAddress', 'PhysicalLocation', 'Contact', 'Person', 'AgentParty', 'ServiceProviderParty', 'PowerOfAttorney', 'FinancialAccount') satisfies count (*[local-name(.) = $child]) = 0">
          <xsl:attribute name="id">ibr-tdd-41</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-41] Only XML elements defined in this specification are allowed to be used</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="($sellerTaxIdExempt or exists($vatPts/cbc:CompanyID)) and count($vatPts) &lt;= 1 and count($otherPts) &lt;= 1" />
      <xsl:otherwise>
        <svrl:failed-assert test="($sellerTaxIdExempt or exists($vatPts/cbc:CompanyID)) and count($vatPts) &lt;= 1 and count($otherPts) &lt;= 1">
          <xsl:attribute name="id">ibr-tdd-42</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-42] The Seller VAT identifier (ibt-031) MUST be present except when the Invoice transaction type (btom-001) is an invoice for import of goods, import of service RCM or profit margin self invoice. The Seller VAT identifier (ibt-031) and the Seller tax registration identifier (ibt-032) MUST NOT be present more than once</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="count(cac:PartyLegalEntity) = 1" />
      <xsl:otherwise>
        <svrl:failed-assert test="count(cac:PartyLegalEntity) = 1">
          <xsl:attribute name="id">ibr-tdd-65</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-65] The <xsl:text />
            <xsl:value-of select="$currentPath" />
            <xsl:text />/cac:PartyLegalEntity element MUST be present exactly once</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>
    <xsl:apply-templates mode="M13" select="*" />
  </xsl:template>

	<!--RULE -->
<xsl:template match="/pxs:TaxData/pxs:ReportedTransaction/pxs:ReportedDocument/cac:AccountingSupplierParty/cac:Party/cac:PartyTaxScheme" mode="M13" priority="1011">
    <svrl:fired-rule context="/pxs:TaxData/pxs:ReportedTransaction/pxs:ReportedDocument/cac:AccountingSupplierParty/cac:Party/cac:PartyTaxScheme" />
    <xsl:variable name="isVATIN" select="exists(cac:TaxScheme/cbc:ID[normalize-space(.) = 'VAT'])" />
    <xsl:variable name="btID" select="if ($isVATIN) then ('ibt-031') else ('ibt-032')" />
    <xsl:variable name="btName" select="if ($isVATIN) then ('Seller VAT identifier') else ('Seller tax registration identifier')" />

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="every $child in ('RegistrationName', 'TaxLevelCode', 'ExemptionReasonCode', 'ExemptionReason', 'RegistrationAddress')                                                    satisfies count (*[local-name(.) = $child]) = 0" />
      <xsl:otherwise>
        <svrl:failed-assert test="every $child in ('RegistrationName', 'TaxLevelCode', 'ExemptionReasonCode', 'ExemptionReason', 'RegistrationAddress') satisfies count (*[local-name(.) = $child]) = 0">
          <xsl:attribute name="id">ibr-tdd-43</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-43] Only XML elements defined in this specification are allowed to be used</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="exists(cbc:CompanyID)" />
      <xsl:otherwise>
        <svrl:failed-assert test="exists(cbc:CompanyID)">
          <xsl:attribute name="id">ibr-tdd-44</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-44] The <xsl:text />
            <xsl:value-of select="$btName" />
            <xsl:text /> (<xsl:text />
            <xsl:value-of select="$btID" />
            <xsl:text />) MUST be present</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="exists(cac:TaxScheme/cbc:ID)" />
      <xsl:otherwise>
        <svrl:failed-assert test="exists(cac:TaxScheme/cbc:ID)">
          <xsl:attribute name="id">ibr-tdd-45</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-45] The Tax scheme code (ibt-031-1) of the Seller VAT identifier (ibt-031), or the tax scheme code of the Seller tax registration identifier (ibt-032), MUST be present</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>
    <xsl:apply-templates mode="M13" select="*" />
  </xsl:template>

	<!--RULE -->
<xsl:template match="/pxs:TaxData/pxs:ReportedTransaction/pxs:ReportedDocument/cac:AccountingSupplierParty/cac:Party/cac:PartyLegalEntity" mode="M13" priority="1010">
    <svrl:fired-rule context="/pxs:TaxData/pxs:ReportedTransaction/pxs:ReportedDocument/cac:AccountingSupplierParty/cac:Party/cac:PartyLegalEntity" />

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="every $child in ('CompanyID', 'RegistrationDate', 'RegistrationExpirationDate', 'CompanyLegalFormCode', 'CompanyLegalForm', 'SoleProprietorshipIndicator', 'CompanyLiquidationStatusCode', 'CorporateStockAmount',  'FullyPaidSharesIndicator', 'RegistrationAddress', 'CorporateRegistrationScheme', 'HeadOfficeParty', 'ShareholderParty')                                                     satisfies count (*[local-name(.) = $child]) = 0" />
      <xsl:otherwise>
        <svrl:failed-assert test="every $child in ('CompanyID', 'RegistrationDate', 'RegistrationExpirationDate', 'CompanyLegalFormCode', 'CompanyLegalForm', 'SoleProprietorshipIndicator', 'CompanyLiquidationStatusCode', 'CorporateStockAmount', 'FullyPaidSharesIndicator', 'RegistrationAddress', 'CorporateRegistrationScheme', 'HeadOfficeParty', 'ShareholderParty') satisfies count (*[local-name(.) = $child]) = 0">
          <xsl:attribute name="id">ibr-tdd-61</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-61] Only XML elements defined in this specification are allowed to be used</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="normalize-space(cbc:RegistrationName[1]) != ''" />
      <xsl:otherwise>
        <svrl:failed-assert test="normalize-space(cbc:RegistrationName[1]) != ''">
          <xsl:attribute name="id">ibr-tdd-62</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-62] The Seller name (ibt-027) MUST be present and MUST NOT be empty</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>
    <xsl:apply-templates mode="M13" select="*" />
  </xsl:template>

	<!--RULE -->
<xsl:template match="/pxs:TaxData/pxs:ReportedTransaction/pxs:ReportedDocument/cac:AccountingCustomerParty" mode="M13" priority="1009">
    <svrl:fired-rule context="/pxs:TaxData/pxs:ReportedTransaction/pxs:ReportedDocument/cac:AccountingCustomerParty" />
    <xsl:variable name="currentPath" select="pxc:genPath(.)" />

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="every $child in ('CustomerAssignedAccountID', 'SupplierAssignedAccountID', 'AdditionalAccountID',                                                                    'DeliveryContact', 'AccountingContact', 'BuyerContact')                                                     satisfies count (*[local-name(.) = $child]) = 0" />
      <xsl:otherwise>
        <svrl:failed-assert test="every $child in ('CustomerAssignedAccountID', 'SupplierAssignedAccountID', 'AdditionalAccountID', 'DeliveryContact', 'AccountingContact', 'BuyerContact') satisfies count (*[local-name(.) = $child]) = 0">
          <xsl:attribute name="id">ibr-tdd-46</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-46] Only XML elements defined in this specification are allowed to be used</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="exists(cac:Party)" />
      <xsl:otherwise>
        <svrl:failed-assert test="exists(cac:Party)">
          <xsl:attribute name="id">ibr-tdd-47</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-47] The <xsl:text />
            <xsl:value-of select="$currentPath" />
            <xsl:text />/cac:Party element MUST be present</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>
    <xsl:apply-templates mode="M13" select="*" />
  </xsl:template>

	<!--RULE -->
<xsl:template match="/pxs:TaxData/pxs:ReportedTransaction/pxs:ReportedDocument/cac:AccountingCustomerParty/cac:Party" mode="M13" priority="1008">
    <svrl:fired-rule context="/pxs:TaxData/pxs:ReportedTransaction/pxs:ReportedDocument/cac:AccountingCustomerParty/cac:Party" />
    <xsl:variable name="currentPath" select="pxc:genPath(.)" />

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="every $child in ('MarkCareIndicator', 'MarkAttentionIndicator', 'WebsiteURI', 'LogoReferenceID', 'EndpointID',                                                                   'IndustryClassificationCode', 'PartyName', 'Language', 'PostalAddress', 'PhysicalLocation', 'Contact', 'Person', 'AgentParty', 'ServiceProviderParty', 'PowerOfAttorney', 'FinancialAccount')                                                    satisfies count (*[local-name(.) = $child]) = 0" />
      <xsl:otherwise>
        <svrl:failed-assert test="every $child in ('MarkCareIndicator', 'MarkAttentionIndicator', 'WebsiteURI', 'LogoReferenceID', 'EndpointID', 'IndustryClassificationCode', 'PartyName', 'Language', 'PostalAddress', 'PhysicalLocation', 'Contact', 'Person', 'AgentParty', 'ServiceProviderParty', 'PowerOfAttorney', 'FinancialAccount') satisfies count (*[local-name(.) = $child]) = 0">
          <xsl:attribute name="id">ibr-tdd-48</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-48] Only XML elements defined in this specification are allowed to be used</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="count(cac:PartyIdentification) &lt;= 1" />
      <xsl:otherwise>
        <svrl:failed-assert test="count(cac:PartyIdentification) &lt;= 1">
          <xsl:attribute name="id">ibr-tdd-94</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-94] The Buyer identifier (ibt-046) MUST NOT be present more than once</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="count(cac:PartyTaxScheme) &lt;= 1" />
      <xsl:otherwise>
        <svrl:failed-assert test="count(cac:PartyTaxScheme) &lt;= 1">
          <xsl:attribute name="id">ibr-tdd-95</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-95] The Buyer VAT identifier (ibt-048) MUST NOT be present more than once</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="count(cac:PartyLegalEntity) = 1" />
      <xsl:otherwise>
        <svrl:failed-assert test="count(cac:PartyLegalEntity) = 1">
          <xsl:attribute name="id">ibr-tdd-66</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-66] The <xsl:text />
            <xsl:value-of select="$currentPath" />
            <xsl:text />/cac:PartyLegalEntity element MUST be present exactly once</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>
    <xsl:apply-templates mode="M13" select="*" />
  </xsl:template>

	<!--RULE -->
<xsl:template match="/pxs:TaxData/pxs:ReportedTransaction/pxs:ReportedDocument/cac:AccountingCustomerParty/cac:Party/cac:PartyIdentification" mode="M13" priority="1007">
    <svrl:fired-rule context="/pxs:TaxData/pxs:ReportedTransaction/pxs:ReportedDocument/cac:AccountingCustomerParty/cac:Party/cac:PartyIdentification" />

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="every $s in cbc:ID/@schemeID satisfies                                                    (not(contains(normalize-space($s), ' ')) and contains($cl_icd, concat(' ', normalize-space($s), ' ')))" />
      <xsl:otherwise>
        <svrl:failed-assert test="every $s in cbc:ID/@schemeID satisfies (not(contains(normalize-space($s), ' ')) and contains($cl_icd, concat(' ', normalize-space($s), ' ')))">
          <xsl:attribute name="id">ibr-tdd-92</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-92] The Buyer identifier Scheme identifier (ibt-046-1) (<xsl:text />
            <xsl:value-of select="cbc:ID/@schemeID" />
            <xsl:text />) MUST be coded according to the ISO 6523 ICD code list</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>
    <xsl:apply-templates mode="M13" select="*" />
  </xsl:template>

	<!--RULE -->
<xsl:template match="/pxs:TaxData/pxs:ReportedTransaction/pxs:ReportedDocument/cac:AccountingCustomerParty/cac:Party/cac:PartyTaxScheme" mode="M13" priority="1006">
    <svrl:fired-rule context="/pxs:TaxData/pxs:ReportedTransaction/pxs:ReportedDocument/cac:AccountingCustomerParty/cac:Party/cac:PartyTaxScheme" />

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="every $child in ('RegistrationName', 'TaxLevelCode', 'ExemptionReasonCode', 'ExemptionReason', 'RegistrationAddress')                                                    satisfies count (*[local-name(.) = $child]) = 0" />
      <xsl:otherwise>
        <svrl:failed-assert test="every $child in ('RegistrationName', 'TaxLevelCode', 'ExemptionReasonCode', 'ExemptionReason', 'RegistrationAddress') satisfies count (*[local-name(.) = $child]) = 0">
          <xsl:attribute name="id">ibr-tdd-49</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-49] Only XML elements defined in this specification are allowed to be used</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="exists(cbc:CompanyID)" />
      <xsl:otherwise>
        <svrl:failed-assert test="exists(cbc:CompanyID)">
          <xsl:attribute name="id">ibr-tdd-50</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-50] The Buyer VAT identifier (ibt-048) MUST be present</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="exists(cac:TaxScheme/cbc:ID)" />
      <xsl:otherwise>
        <svrl:failed-assert test="exists(cac:TaxScheme/cbc:ID)">
          <xsl:attribute name="id">ibr-tdd-97</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-97] The Buyer Tax scheme code (ibt-048-1) MUST be present</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>
    <xsl:apply-templates mode="M13" select="*" />
  </xsl:template>

	<!--RULE -->
<xsl:template match="/pxs:TaxData/pxs:ReportedTransaction/pxs:ReportedDocument/cac:AccountingCustomerParty/cac:Party/cac:PartyLegalEntity" mode="M13" priority="1005">
    <svrl:fired-rule context="/pxs:TaxData/pxs:ReportedTransaction/pxs:ReportedDocument/cac:AccountingCustomerParty/cac:Party/cac:PartyLegalEntity" />

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="every $child in ('CompanyID', 'RegistrationDate', 'RegistrationExpirationDate', 'CompanyLegalFormCode', 'CompanyLegalForm', 'SoleProprietorshipIndicator', 'CompanyLiquidationStatusCode', 'CorporateStockAmount',  'FullyPaidSharesIndicator', 'RegistrationAddress', 'CorporateRegistrationScheme', 'HeadOfficeParty', 'ShareholderParty')                                                     satisfies count (*[local-name(.) = $child]) = 0" />
      <xsl:otherwise>
        <svrl:failed-assert test="every $child in ('CompanyID', 'RegistrationDate', 'RegistrationExpirationDate', 'CompanyLegalFormCode', 'CompanyLegalForm', 'SoleProprietorshipIndicator', 'CompanyLiquidationStatusCode', 'CorporateStockAmount', 'FullyPaidSharesIndicator', 'RegistrationAddress', 'CorporateRegistrationScheme', 'HeadOfficeParty', 'ShareholderParty') satisfies count (*[local-name(.) = $child]) = 0">
          <xsl:attribute name="id">ibr-tdd-63</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-63] Only XML elements defined in this specification are allowed to be used</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="normalize-space(cbc:RegistrationName[1]) != ''" />
      <xsl:otherwise>
        <svrl:failed-assert test="normalize-space(cbc:RegistrationName[1]) != ''">
          <xsl:attribute name="id">ibr-tdd-64</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-64] The Buyer name (ibt-044) MUST be present and MUST NOT be empty</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>
    <xsl:apply-templates mode="M13" select="*" />
  </xsl:template>

	<!--RULE -->
<xsl:template match="/pxs:TaxData/pxs:ReportedTransaction/pxs:ReportedDocument/cac:TaxTotal" mode="M13" priority="1004">
    <svrl:fired-rule context="/pxs:TaxData/pxs:ReportedTransaction/pxs:ReportedDocument/cac:TaxTotal" />

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="every $child in ('RoundingAmount', 'TaxEvidenceIndicator', 'TaxIncludedIndicator', 'TaxSubtotal')                                                     satisfies count (*[local-name(.) = $child]) = 0" />
      <xsl:otherwise>
        <svrl:failed-assert test="every $child in ('RoundingAmount', 'TaxEvidenceIndicator', 'TaxIncludedIndicator', 'TaxSubtotal') satisfies count (*[local-name(.) = $child]) = 0">
          <xsl:attribute name="id">ibr-tdd-51</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-51] Only XML elements defined in this specification are allowed to be used</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>
    <xsl:apply-templates mode="M13" select="*" />
  </xsl:template>

	<!--RULE -->
<xsl:template match="/pxs:TaxData/pxs:ReportedTransaction/pxs:ReportedDocument/pxs:MonetaryTotal" mode="M13" priority="1003">
    <svrl:fired-rule context="/pxs:TaxData/pxs:ReportedTransaction/pxs:ReportedDocument/pxs:MonetaryTotal" />
    <xsl:variable name="dc" select="normalize-space(../cbc:DocumentCurrencyCode[1])" />

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="exists(cbc:TaxExclusiveAmount)" />
      <xsl:otherwise>
        <svrl:failed-assert test="exists(cbc:TaxExclusiveAmount)">
          <xsl:attribute name="id">ibr-tdd-52</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-52] The Invoice total amount without VAT (ibt-109) MUST be present</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="cbc:TaxExclusiveAmount/@currencyID = $dc" />
      <xsl:otherwise>
        <svrl:failed-assert test="cbc:TaxExclusiveAmount/@currencyID = $dc">
          <xsl:attribute name="id">ibr-tdd-53</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-53] The Invoice total amount without VAT (ibt-109) currency MUST match the Document currency code (ibt-005) (<xsl:text />
            <xsl:value-of select="$dc" />
            <xsl:text />)</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="not(exists(cbc:TaxInclusiveAmount))" />
      <xsl:otherwise>
        <svrl:failed-assert test="not(exists(cbc:TaxInclusiveAmount))">
          <xsl:attribute name="id">ibr-tdd-54</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-54] Only XML elements defined in this specification are allowed to be used</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>
    <xsl:apply-templates mode="M13" select="*" />
  </xsl:template>

	<!--RULE -->
<xsl:template match="/pxs:TaxData/pxs:ReportedTransaction/pxs:CustomContent" mode="M13" priority="1002">
    <svrl:fired-rule context="/pxs:TaxData/pxs:ReportedTransaction/pxs:CustomContent" />
    <xsl:variable name="currentPath" select="pxc:genPath(.)" />

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="exists(cbc:Value)" />
      <xsl:otherwise>
        <svrl:failed-assert test="exists(cbc:Value)">
          <xsl:attribute name="id">ibr-tdd-55</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-55] The <xsl:text />
            <xsl:value-of select="$currentPath" />
            <xsl:text /> MUST use the simple cbc:Value element</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="not(normalize-space((cbc:ID)[1]) = 'btom-020')                                                  or (every $v in cbc:Value satisfies                                                      (normalize-space($v) castable as xs:decimal                                                       and (not(contains(normalize-space($v), '.'))                                                            or string-length(substring-after(normalize-space($v), '.')) le 3)))" />
      <xsl:otherwise>
        <svrl:failed-assert test="not(normalize-space((cbc:ID)[1]) = 'btom-020') or (every $v in cbc:Value satisfies (normalize-space($v) castable as xs:decimal and (not(contains(normalize-space($v), '.')) or string-length(substring-after(normalize-space($v), '.')) le 3)))">
          <xsl:attribute name="id">ibr-tdd-98</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-98] The Total amount due (profit margin) (btom-020) (<xsl:text />
            <xsl:value-of select="cbc:Value" />
            <xsl:text />) MUST be a number with a maximum of 3 decimals, using a period as decimal separator</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>
    <xsl:apply-templates mode="M13" select="*" />
  </xsl:template>

	<!--RULE -->
<xsl:template match="/pxs:TaxData/pxs:ReportedTransaction/pxs:SourceDocument" mode="M13" priority="1001">
    <svrl:fired-rule context="/pxs:TaxData/pxs:ReportedTransaction/pxs:SourceDocument" />
    <xsl:variable name="currentPath" select="pxc:genPath(.)" />

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="every $child in ('ID', 'Name', 'ExtensionAgencyID', 'ExtensionAgencyName', 'ExtensionVersionID', 'ExtensionAgencyURI',                                                                   'ExtensionURI', 'ExtensionReasonCode', 'ExtensionReason')                                                     satisfies count (*[local-name(.) = $child]) = 0" />
      <xsl:otherwise>
        <svrl:failed-assert test="every $child in ('ID', 'Name', 'ExtensionAgencyID', 'ExtensionAgencyName', 'ExtensionVersionID', 'ExtensionAgencyURI', 'ExtensionURI', 'ExtensionReasonCode', 'ExtensionReason') satisfies count (*[local-name(.) = $child]) = 0">
          <xsl:attribute name="id">ibr-tdd-56</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-56] Only XML elements defined in this specification are allowed to be used</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>
    <xsl:apply-templates mode="M13" select="*" />
  </xsl:template>

	<!--RULE -->
<xsl:template match="/pxs:TaxData/pxs:ReportedTransaction/pxs:SourceDocument/cec:ExtensionContent" mode="M13" priority="1000">
    <svrl:fired-rule context="/pxs:TaxData/pxs:ReportedTransaction/pxs:SourceDocument/cec:ExtensionContent" />

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="exists(inv:Invoice) or exists(cn:CreditNote)" />
      <xsl:otherwise>
        <svrl:failed-assert test="exists(inv:Invoice) or exists(cn:CreditNote)">
          <xsl:attribute name="id">ibr-tdd-57</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-57] The Invoice XML (tdt-012) MUST contain either a UBL 2.1 Invoice or a UBL 2.1 Credit Note</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>
    <xsl:apply-templates mode="M13" select="*" />
  </xsl:template>
  <xsl:template match="text()" mode="M13" priority="-1" />
  <xsl:template match="@*|node()" mode="M13" priority="-2">
    <xsl:apply-templates mode="M13" select="*" />
  </xsl:template>

<!--PATTERN source-consistency-->


	<!--RULE -->
<xsl:template match="/pxs:TaxData/pxs:ReportedTransaction/pxs:ReportedDocument" mode="M14" priority="1000">
    <svrl:fired-rule context="/pxs:TaxData/pxs:ReportedTransaction/pxs:ReportedDocument" />
    <xsl:variable name="src" select="(../pxs:SourceDocument/cec:ExtensionContent/inv:Invoice | ../pxs:SourceDocument/cec:ExtensionContent/cn:CreditNote)[1]" />
    <xsl:variable name="srcDcc" select="normalize-space(($src/cbc:DocumentCurrencyCode)[1])" />
    <xsl:variable name="srcTcc" select="normalize-space(($src/cbc:TaxCurrencyCode)[1])" />
    <xsl:variable name="dcc" select="normalize-space(cbc:DocumentCurrencyCode[1])" />
    <xsl:variable name="tcc" select="normalize-space(cbc:TaxCurrencyCode[1])" />
    <xsl:variable name="srcSeller" select="$src/cac:AccountingSupplierParty" />
    <xsl:variable name="srcBuyer" select="$src/cac:AccountingCustomerParty/cac:Party" />
    <xsl:variable name="tddSeller" select="cac:AccountingSupplierParty" />
    <xsl:variable name="tddBuyer" select="cac:AccountingCustomerParty/cac:Party" />
    <xsl:variable name="tddSellerVat" select="$tddSeller/cac:Party/cac:PartyTaxScheme[cac:TaxScheme/cbc:ID[normalize-space(.) = 'VAT']]" />
    <xsl:variable name="srcSellerVat" select="$srcSeller/cac:Party/cac:PartyTaxScheme[cac:TaxScheme/cbc:ID[normalize-space(.) = 'VAT']]" />
    <xsl:variable name="srcBuyerVat" select="$srcBuyer/cac:PartyTaxScheme[cac:TaxScheme/cbc:ID[normalize-space(.) = 'VAT']]" />
    <xsl:variable name="tddSellerTax" select="$tddSeller/cac:Party/cac:PartyTaxScheme[not(cac:TaxScheme/cbc:ID[normalize-space(.) = 'VAT'])]" />
    <xsl:variable name="srcSellerTax" select="$srcSeller/cac:Party/cac:PartyTaxScheme[not(cac:TaxScheme/cbc:ID[normalize-space(.) = 'VAT'])]" />
    <xsl:variable name="pmTotal" select="../pxs:CustomContent[cbc:ID[normalize-space(.) = 'btom-020']]/cbc:Value" />
    <xsl:variable name="srcPmTotal" select="$src/cac:AdditionalDocumentReference[cbc:DocumentTypeCode[normalize-space(.) = 'PM_TOTAL']]/cbc:DocumentDescription" />

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="pxc:sameValue(cbc:ID, $src/cbc:ID)" />
      <xsl:otherwise>
        <svrl:failed-assert test="pxc:sameValue(cbc:ID, $src/cbc:ID)">
          <xsl:attribute name="id">ibr-tdd-67</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-67] The Invoice number (ibt-001) (<xsl:text />
            <xsl:value-of select="cbc:ID" />
            <xsl:text />) MUST match the source document (<xsl:text />
            <xsl:value-of select="$src/cbc:ID" />
            <xsl:text />)</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="pxc:sameValue(cbc:UUID/lower-case(normalize-space(.)), $src/cbc:UUID/lower-case(normalize-space(.)))" />
      <xsl:otherwise>
        <svrl:failed-assert test="pxc:sameValue(cbc:UUID/lower-case(normalize-space(.)), $src/cbc:UUID/lower-case(normalize-space(.)))">
          <xsl:attribute name="id">ibr-tdd-68</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-68] The Unique Identifier Number (btom-002) (<xsl:text />
            <xsl:value-of select="cbc:UUID" />
            <xsl:text />) MUST match the source document (<xsl:text />
            <xsl:value-of select="$src/cbc:UUID" />
            <xsl:text />)</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="pxc:sameValue(cbc:IssueDate, $src/cbc:IssueDate)" />
      <xsl:otherwise>
        <svrl:failed-assert test="pxc:sameValue(cbc:IssueDate, $src/cbc:IssueDate)">
          <xsl:attribute name="id">ibr-tdd-69</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-69] The Invoice issue date (ibt-002) (<xsl:text />
            <xsl:value-of select="cbc:IssueDate" />
            <xsl:text />) MUST match the source document (<xsl:text />
            <xsl:value-of select="$src/cbc:IssueDate" />
            <xsl:text />)</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="pxc:sameTime(cbc:IssueTime, $src/cbc:IssueTime)" />
      <xsl:otherwise>
        <svrl:failed-assert test="pxc:sameTime(cbc:IssueTime, $src/cbc:IssueTime)">
          <xsl:attribute name="id">ibr-tdd-70</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-70] The Invoice issue time (ibt-168) (<xsl:text />
            <xsl:value-of select="cbc:IssueTime" />
            <xsl:text />) MUST match the source document (<xsl:text />
            <xsl:value-of select="$src/cbc:IssueTime" />
            <xsl:text />)</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="pxc:sameValue(pxs:DocumentTypeCode, $src/cbc:InvoiceTypeCode | $src/cbc:CreditNoteTypeCode)" />
      <xsl:otherwise>
        <svrl:failed-assert test="pxc:sameValue(pxs:DocumentTypeCode, $src/cbc:InvoiceTypeCode | $src/cbc:CreditNoteTypeCode)">
          <xsl:attribute name="id">ibr-tdd-71</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-71] The Invoice type code (ibt-003) (<xsl:text />
            <xsl:value-of select="pxs:DocumentTypeCode" />
            <xsl:text />) MUST match the source document (<xsl:text />
            <xsl:value-of select="$src/cbc:InvoiceTypeCode | $src/cbc:CreditNoteTypeCode" />
            <xsl:text />)</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="pxc:sameValue(cbc:ProfileID, $src/cbc:ProfileID)" />
      <xsl:otherwise>
        <svrl:failed-assert test="pxc:sameValue(cbc:ProfileID, $src/cbc:ProfileID)">
          <xsl:attribute name="id">ibr-tdd-72</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-72] The Business process type (ibt-023) (<xsl:text />
            <xsl:value-of select="cbc:ProfileID" />
            <xsl:text />) MUST match the source document (<xsl:text />
            <xsl:value-of select="$src/cbc:ProfileID" />
            <xsl:text />)</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="pxc:sameValue(cbc:CustomizationID, $src/cbc:CustomizationID)" />
      <xsl:otherwise>
        <svrl:failed-assert test="pxc:sameValue(cbc:CustomizationID, $src/cbc:CustomizationID)">
          <xsl:attribute name="id">ibr-tdd-73</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-73] The Specification identifier (ibt-024) (<xsl:text />
            <xsl:value-of select="cbc:CustomizationID" />
            <xsl:text />) MUST match the source document (<xsl:text />
            <xsl:value-of select="$src/cbc:CustomizationID" />
            <xsl:text />)</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="pxc:sameValue(cbc:DocumentCurrencyCode, $src/cbc:DocumentCurrencyCode)" />
      <xsl:otherwise>
        <svrl:failed-assert test="pxc:sameValue(cbc:DocumentCurrencyCode, $src/cbc:DocumentCurrencyCode)">
          <xsl:attribute name="id">ibr-tdd-74</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-74] The Document currency code (ibt-005) (<xsl:text />
            <xsl:value-of select="cbc:DocumentCurrencyCode" />
            <xsl:text />) MUST match the source document (<xsl:text />
            <xsl:value-of select="$src/cbc:DocumentCurrencyCode" />
            <xsl:text />)</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="pxc:sameValue(cbc:TaxCurrencyCode, $src/cbc:TaxCurrencyCode)" />
      <xsl:otherwise>
        <svrl:failed-assert test="pxc:sameValue(cbc:TaxCurrencyCode, $src/cbc:TaxCurrencyCode)">
          <xsl:attribute name="id">ibr-tdd-75</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-75] The Accounting currency code (ibt-006) (<xsl:text />
            <xsl:value-of select="cbc:TaxCurrencyCode" />
            <xsl:text />) MUST match the source document (<xsl:text />
            <xsl:value-of select="$src/cbc:TaxCurrencyCode" />
            <xsl:text />)</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="pxc:sameAmount(pxs:MonetaryTotal/cbc:TaxExclusiveAmount, $src/cac:LegalMonetaryTotal/cbc:TaxExclusiveAmount)" />
      <xsl:otherwise>
        <svrl:failed-assert test="pxc:sameAmount(pxs:MonetaryTotal/cbc:TaxExclusiveAmount, $src/cac:LegalMonetaryTotal/cbc:TaxExclusiveAmount)">
          <xsl:attribute name="id">ibr-tdd-76</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-76] The Invoice total amount without VAT (ibt-109) (<xsl:text />
            <xsl:value-of select="pxs:MonetaryTotal/cbc:TaxExclusiveAmount" />
            <xsl:text />) MUST match the source document (<xsl:text />
            <xsl:value-of select="$src/cac:LegalMonetaryTotal/cbc:TaxExclusiveAmount" />
            <xsl:text />)</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="pxc:sameAmount(cac:TaxTotal/cbc:TaxAmount[@currencyID = $dcc], $src/cac:TaxTotal/cbc:TaxAmount[@currencyID = $srcDcc])" />
      <xsl:otherwise>
        <svrl:failed-assert test="pxc:sameAmount(cac:TaxTotal/cbc:TaxAmount[@currencyID = $dcc], $src/cac:TaxTotal/cbc:TaxAmount[@currencyID = $srcDcc])">
          <xsl:attribute name="id">ibr-tdd-77</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-77] The Invoice total VAT amount (ibt-110) (<xsl:text />
            <xsl:value-of select="cac:TaxTotal/cbc:TaxAmount[@currencyID = $dcc]" />
            <xsl:text />) MUST match the source document (<xsl:text />
            <xsl:value-of select="$src/cac:TaxTotal/cbc:TaxAmount[@currencyID = $srcDcc]" />
            <xsl:text />)</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="pxc:sameAmount(cac:TaxTotal/cbc:TaxAmount[@currencyID = $tcc and $tcc != ''], $src/cac:TaxTotal/cbc:TaxAmount[@currencyID = $srcTcc])" />
      <xsl:otherwise>
        <svrl:failed-assert test="pxc:sameAmount(cac:TaxTotal/cbc:TaxAmount[@currencyID = $tcc and $tcc != ''], $src/cac:TaxTotal/cbc:TaxAmount[@currencyID = $srcTcc])">
          <xsl:attribute name="id">ibr-tdd-78</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-78] The Invoice total VAT amount in tax accounting currency (ibt-111) (<xsl:text />
            <xsl:value-of select="cac:TaxTotal/cbc:TaxAmount[@currencyID = $tcc and $tcc != '']" />
            <xsl:text />) MUST match the source document (<xsl:text />
            <xsl:value-of select="$src/cac:TaxTotal/cbc:TaxAmount[@currencyID = $srcTcc]" />
            <xsl:text />)</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="pxc:sameAmount($pmTotal, $srcPmTotal)" />
      <xsl:otherwise>
        <svrl:failed-assert test="pxc:sameAmount($pmTotal, $srcPmTotal)">
          <xsl:attribute name="id">ibr-tdd-79</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-79] The Total amount due (profit margin) (btom-020) (<xsl:text />
            <xsl:value-of select="$pmTotal" />
            <xsl:text />) MUST match the source document (<xsl:text />
            <xsl:value-of select="$srcPmTotal" />
            <xsl:text />)</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="pxc:sameValue($tddSeller/cbc:AdditionalAccountID/lower-case(normalize-space(.)), $srcSeller/cbc:AdditionalAccountID/lower-case(normalize-space(.)))" />
      <xsl:otherwise>
        <svrl:failed-assert test="pxc:sameValue($tddSeller/cbc:AdditionalAccountID/lower-case(normalize-space(.)), $srcSeller/cbc:AdditionalAccountID/lower-case(normalize-space(.)))">
          <xsl:attribute name="id">ibr-tdd-80</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-80] The Seller UUID (btom-004) (<xsl:text />
            <xsl:value-of select="$tddSeller/cbc:AdditionalAccountID" />
            <xsl:text />) MUST match the source document (<xsl:text />
            <xsl:value-of select="$srcSeller/cbc:AdditionalAccountID" />
            <xsl:text />)</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="pxc:sameValue($tddSellerVat/cbc:CompanyID, $srcSellerVat/cbc:CompanyID)" />
      <xsl:otherwise>
        <svrl:failed-assert test="pxc:sameValue($tddSellerVat/cbc:CompanyID, $srcSellerVat/cbc:CompanyID)">
          <xsl:attribute name="id">ibr-tdd-81</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-81] The Seller VAT identifier (ibt-031) (<xsl:text />
            <xsl:value-of select="$tddSellerVat/cbc:CompanyID" />
            <xsl:text />) MUST match the source document (<xsl:text />
            <xsl:value-of select="$srcSellerVat/cbc:CompanyID" />
            <xsl:text />)</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="every $pts in $tddSeller/cac:Party/cac:PartyTaxScheme satisfies                                                    (empty($srcSeller/cac:Party/cac:PartyTaxScheme[normalize-space(cbc:CompanyID[1]) = normalize-space($pts/cbc:CompanyID[1])])                                                     or (some $srcPts in $srcSeller/cac:Party/cac:PartyTaxScheme[normalize-space(cbc:CompanyID[1]) = normalize-space($pts/cbc:CompanyID[1])]                                                         satisfies pxc:sameValue($pts/cac:TaxScheme/cbc:ID, $srcPts/cac:TaxScheme/cbc:ID)))" />
      <xsl:otherwise>
        <svrl:failed-assert test="every $pts in $tddSeller/cac:Party/cac:PartyTaxScheme satisfies (empty($srcSeller/cac:Party/cac:PartyTaxScheme[normalize-space(cbc:CompanyID[1]) = normalize-space($pts/cbc:CompanyID[1])]) or (some $srcPts in $srcSeller/cac:Party/cac:PartyTaxScheme[normalize-space(cbc:CompanyID[1]) = normalize-space($pts/cbc:CompanyID[1])] satisfies pxc:sameValue($pts/cac:TaxScheme/cbc:ID, $srcPts/cac:TaxScheme/cbc:ID)))">
          <xsl:attribute name="id">ibr-tdd-82</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-82] The Tax scheme code (ibt-031-1) of the Seller VAT identifier (ibt-031) and the tax scheme code of the Seller tax registration identifier (ibt-032) (<xsl:text />
            <xsl:value-of select="string-join($tddSeller/cac:Party/cac:PartyTaxScheme/cac:TaxScheme/cbc:ID, ', ')" />
            <xsl:text />) MUST match the tax scheme code of the same identifier in the source document (<xsl:text />
            <xsl:value-of select="string-join($srcSeller/cac:Party/cac:PartyTaxScheme/cac:TaxScheme/cbc:ID, ', ')" />
            <xsl:text />)</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="pxc:sameValue($tddSellerTax/cbc:CompanyID, $srcSellerTax/cbc:CompanyID)" />
      <xsl:otherwise>
        <svrl:failed-assert test="pxc:sameValue($tddSellerTax/cbc:CompanyID, $srcSellerTax/cbc:CompanyID)">
          <xsl:attribute name="id">ibr-tdd-93</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-93] The Seller tax registration identifier (ibt-032) (<xsl:text />
            <xsl:value-of select="$tddSellerTax/cbc:CompanyID" />
            <xsl:text />) MUST match the source document (<xsl:text />
            <xsl:value-of select="$srcSellerTax/cbc:CompanyID" />
            <xsl:text />)</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="pxc:sameValue($tddSeller/cac:Party/cac:PartyLegalEntity/cbc:RegistrationName, $srcSeller/cac:Party/cac:PartyLegalEntity/cbc:RegistrationName)" />
      <xsl:otherwise>
        <svrl:failed-assert test="pxc:sameValue($tddSeller/cac:Party/cac:PartyLegalEntity/cbc:RegistrationName, $srcSeller/cac:Party/cac:PartyLegalEntity/cbc:RegistrationName)">
          <xsl:attribute name="id">ibr-tdd-83</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-83] The Seller name (ibt-027) (<xsl:text />
            <xsl:value-of select="$tddSeller/cac:Party/cac:PartyLegalEntity/cbc:RegistrationName" />
            <xsl:text />) MUST match the source document (<xsl:text />
            <xsl:value-of select="$srcSeller/cac:Party/cac:PartyLegalEntity/cbc:RegistrationName" />
            <xsl:text />)</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="pxc:sameValue($tddBuyer/cac:PartyIdentification/cbc:ID, $srcBuyer/cac:PartyIdentification/cbc:ID)" />
      <xsl:otherwise>
        <svrl:failed-assert test="pxc:sameValue($tddBuyer/cac:PartyIdentification/cbc:ID, $srcBuyer/cac:PartyIdentification/cbc:ID)">
          <xsl:attribute name="id">ibr-tdd-84</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-84] The Buyer identifier (ibt-046) (<xsl:text />
            <xsl:value-of select="$tddBuyer/cac:PartyIdentification/cbc:ID" />
            <xsl:text />) MUST match the source document (<xsl:text />
            <xsl:value-of select="$srcBuyer/cac:PartyIdentification/cbc:ID" />
            <xsl:text />)</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="pxc:sameValue($tddBuyer/cac:PartyIdentification/cbc:ID/@schemeID, $srcBuyer/cac:PartyIdentification/cbc:ID/@schemeID)" />
      <xsl:otherwise>
        <svrl:failed-assert test="pxc:sameValue($tddBuyer/cac:PartyIdentification/cbc:ID/@schemeID, $srcBuyer/cac:PartyIdentification/cbc:ID/@schemeID)">
          <xsl:attribute name="id">ibr-tdd-85</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-85] The Buyer identifier Scheme identifier (ibt-046-1) (<xsl:text />
            <xsl:value-of select="$tddBuyer/cac:PartyIdentification/cbc:ID/@schemeID" />
            <xsl:text />) MUST match the source document (<xsl:text />
            <xsl:value-of select="$srcBuyer/cac:PartyIdentification/cbc:ID/@schemeID" />
            <xsl:text />)</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="pxc:sameValue($tddBuyer/cac:PartyTaxScheme/cbc:CompanyID, $srcBuyerVat/cbc:CompanyID)" />
      <xsl:otherwise>
        <svrl:failed-assert test="pxc:sameValue($tddBuyer/cac:PartyTaxScheme/cbc:CompanyID, $srcBuyerVat/cbc:CompanyID)">
          <xsl:attribute name="id">ibr-tdd-86</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-86] The Buyer VAT identifier (ibt-048) (<xsl:text />
            <xsl:value-of select="$tddBuyer/cac:PartyTaxScheme/cbc:CompanyID" />
            <xsl:text />) MUST match the source document (<xsl:text />
            <xsl:value-of select="$srcBuyerVat/cbc:CompanyID" />
            <xsl:text />)</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="pxc:sameValue($tddBuyer/cac:PartyTaxScheme/cac:TaxScheme/cbc:ID, $srcBuyerVat/cac:TaxScheme/cbc:ID)" />
      <xsl:otherwise>
        <svrl:failed-assert test="pxc:sameValue($tddBuyer/cac:PartyTaxScheme/cac:TaxScheme/cbc:ID, $srcBuyerVat/cac:TaxScheme/cbc:ID)">
          <xsl:attribute name="id">ibr-tdd-87</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-87] The Buyer Tax scheme code (ibt-048-1) (<xsl:text />
            <xsl:value-of select="$tddBuyer/cac:PartyTaxScheme/cac:TaxScheme/cbc:ID" />
            <xsl:text />) MUST match the source document (<xsl:text />
            <xsl:value-of select="$srcBuyerVat/cac:TaxScheme/cbc:ID" />
            <xsl:text />)</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>

		<!--ASSERT -->
<xsl:choose>
      <xsl:when test="pxc:sameValue($tddBuyer/cac:PartyLegalEntity/cbc:RegistrationName, $srcBuyer/cac:PartyLegalEntity/cbc:RegistrationName)" />
      <xsl:otherwise>
        <svrl:failed-assert test="pxc:sameValue($tddBuyer/cac:PartyLegalEntity/cbc:RegistrationName, $srcBuyer/cac:PartyLegalEntity/cbc:RegistrationName)">
          <xsl:attribute name="id">ibr-tdd-88</xsl:attribute>
          <xsl:attribute name="flag">fatal</xsl:attribute>
          <xsl:attribute name="location">
            <xsl:apply-templates mode="schematron-select-full-path" select="." />
          </xsl:attribute>
          <svrl:text>[ibr-tdd-88] The Buyer name (ibt-044) (<xsl:text />
            <xsl:value-of select="$tddBuyer/cac:PartyLegalEntity/cbc:RegistrationName" />
            <xsl:text />) MUST match the source document (<xsl:text />
            <xsl:value-of select="$srcBuyer/cac:PartyLegalEntity/cbc:RegistrationName" />
            <xsl:text />)</svrl:text>
        </svrl:failed-assert>
      </xsl:otherwise>
    </xsl:choose>
    <xsl:apply-templates mode="M14" select="*" />
  </xsl:template>
  <xsl:template match="text()" mode="M14" priority="-1" />
  <xsl:template match="@*|node()" mode="M14" priority="-2">
    <xsl:apply-templates mode="M14" select="*" />
  </xsl:template>
</xsl:stylesheet>
