Function setturretposition%(arg0.actortype, arg1%)
    Local local0%
    For local0 = $01 To $0A Step $01
        Select arg0\Field25
            Case $01
                arg0\Field71[local0] = (0.2333333 * arg0\Field51)
                arg0\Field72[local0] = (0.4888889 * arg0\Field52)
            Case $02
                arg0\Field71[local0] = (0.2333333 * arg0\Field51)
                arg0\Field72[local0] = (0.4888889 * arg0\Field52)
            Case $03
                arg0\Field71[local0] = (0.1555556 * arg0\Field51)
                arg0\Field72[local0] = (0.5111111 * arg0\Field52)
            Case $04
                arg0\Field71[local0] = (0.06666667 * arg0\Field51)
                arg0\Field72[local0] = (0.5333334 * arg0\Field52)
            Case $05
                arg0\Field71[local0] = (0.1444445 * arg0\Field51)
                arg0\Field72[local0] = (0.5333334 * arg0\Field52)
            Case $06
                arg0\Field71[local0] = (0.1444445 * arg0\Field51)
                arg0\Field72[local0] = (0.5666667 * arg0\Field52)
            Case $07
                arg0\Field71[local0] = (0.1222222 * arg0\Field51)
                arg0\Field72[local0] = (0.5888889 * arg0\Field52)
            Case $08
                arg0\Field71[local0] = (0.1 * arg0\Field51)
                arg0\Field72[local0] = (0.5444444 * arg0\Field52)
        End Select
        If (((arg1 = player($01)\Field1) And (player($01)\Field16 = $01)) <> 0) Then
            arg0\Field71[local0] = (0.1555556 * arg0\Field51)
            arg0\Field72[local0] = (0.5111111 * arg0\Field52)
        EndIf
        If (((arg1 = player($02)\Field1) And (player($02)\Field16 = $01)) <> 0) Then
            arg0\Field71[local0] = (0.1555556 * arg0\Field51)
            arg0\Field72[local0] = (0.5111111 * arg0\Field52)
        EndIf
    Next
    Return $00
End Function