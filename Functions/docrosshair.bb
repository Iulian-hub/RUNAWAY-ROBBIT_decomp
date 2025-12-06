Function docrosshair%(arg0.playertype)
    Local local0#
    If (gamemode = $03) Then
        positionentity(arg0\Field2, forcep1crosshairx, forcep1crosshairy, 0.0, $00)
        If (arg0 = player($01)) Then
            EntityColor(arg0\Field2, 55.0, 255.0, 0.0)
        EndIf
        If (arg0 = player($02)) Then
            EntityColor(arg0\Field2, 255.0, 55.0, 0.0)
        EndIf
        hideentity(arg0\Field2)
        Return $00
    EndIf
    If (((arg0\Field3 = $00) Or (arg0\Field3 = $02)) <> 0) Then
        local0 = (0.01757812 * (Float GraphicsWidth()))
        If (arg0\Field3 = $00) Then
            movemouse((Int (((local0 * keyforcex) * fl\Field1) + (Float mousex()))), (Int (((local0 * keyforcey) * fl\Field1) + (Float mousey()))))
            to3d((Float mousex()), (Float mousey()), $00, $00)
            positionentity(arg0\Field2, x3d, y3d, 0.0, $00)
        Else
            movekeyboard((((local0 * keyforcex) * fl\Field1) + keyboardx), (((local0 * keyforcey) * fl\Field1) + keyboardy))
            to3d(keyboardx, keyboardy, $00, $00)
            positionentity(arg0\Field2, x3d, y3d, 0.0, $00)
        EndIf
    EndIf
    If ((((arg0\Field3 = $00) Or (arg0\Field3 = $01)) And ((0.0 <> msx) Or (0.0 <> msy))) <> 0) Then
        to3d((Float mousex()), (Float mousey()), $00, $00)
        positionentity(arg0\Field2, x3d, y3d, 0.0, $00)
    EndIf
    If (arg0 = player($01)) Then
        EntityColor(arg0\Field2, 55.0, 255.0, 0.0)
    EndIf
    If (arg0 = player($02)) Then
        EntityColor(arg0\Field2, 255.0, 55.0, 0.0)
    EndIf
    If (((0.0 <> gameovertime) Or (0.0 <> wintime)) <> 0) Then
        hideentity(arg0\Field2)
    EndIf
    Return $00
End Function