Function loopstuff%()
    If ((keydown($01) And (escapedown = $00)) <> 0) Then
        escapedown = $01
        If ((((((currentmenu = $00) And (gamemode <> $03)) And (0.0 < leveltime)) And (0.0 = gameovertime)) And (0.0 = wintime)) <> 0) Then
            changemenu($01, 0.0, 0.0)
        ElseIf (currentmenu = $01) Then
            changemenu($00, 0.0, 0.0)
        EndIf
    EndIf
    If (keydown($01) = $00) Then
        escapedown = $00
    EndIf
    Return $00
End Function
